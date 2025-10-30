package com.evaluacion.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.evaluacion.dao.EventDAO;
import com.evaluacion.model.Event;
import com.evaluacion.model.Student;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/events/edit")
public class EventEditarServlet extends HttpServlet {

    private static final String EDIT_FORM_JSP = "/pages/editar.jsp";
    private EventDAO eventDAO;

    @Override
    public void init() {
        eventDAO = new EventDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        Student student = (Student) session.getAttribute("student");

        String idStr = req.getParameter("id");
        if (idStr == null || idStr.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/events?err=Selecciona+un+evento+para+editar");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException nfe) {
            resp.sendRedirect(req.getContextPath() + "/events?err=Id+inválido");
            return;
        }

        Optional<Event> evOpt = eventDAO.buscarPorId(id);
        if (evOpt.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/events?err=Evento+no+encontrado");
            return;
        }
        Event ev = evOpt.get();
        if (ev.getStudentId() != student.getId()) {
            resp.sendRedirect(req.getContextPath() + "/events?err=No+autorizado");
            return;
        }

        req.setAttribute("event", ev);
        req.setAttribute("form_id", ev.getId());
        req.setAttribute("form_title", ev.getTitle());
        req.setAttribute("form_description", ev.getDescription());
        req.setAttribute("form_event_date", ev.getEventDate());
        req.setAttribute("form_event_type", ev.getEventType());

        req.setAttribute("sideActive", "edit");
        req.getRequestDispatcher(EDIT_FORM_JSP).forward(req, resp);
    }
}
