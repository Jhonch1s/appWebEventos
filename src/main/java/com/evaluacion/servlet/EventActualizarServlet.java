package com.evaluacion.servlet;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.evaluacion.dao.EventDAO;
import com.evaluacion.model.Event;
import com.evaluacion.model.Student;

import java.io.IOException;
import java.sql.Date;
import java.util.Optional;

@WebServlet("/events/update")
public class EventActualizarServlet extends HttpServlet {

    private static final String EDIT_FORM_JSP = "/pagecontext/events/editarEvento.jsp";
    private EventDAO eventDAO;

    @Override
    public void init() {
        eventDAO = new EventDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        Student student = (Student) session.getAttribute("student");

        String idStr = trim(req.getParameter("id"));
        String title = trim(req.getParameter("title"));
        String description = trim(req.getParameter("description"));
        String eventDateStr = trim(req.getParameter("event_date"));
        String eventType = trim(req.getParameter("event_type"));

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            backToForm(req, resp, "Id inválido.", idStr, title, description, eventDateStr, eventType);
            return;
        }
        if (title.isEmpty() || eventDateStr.isEmpty() || eventType.isEmpty()) {
            backToForm(req, resp, "Completá los campos obligatorios (título, fecha, tipo).",
                    idStr, title, description, eventDateStr, eventType);
            return;
        }

        Date eventDate;
        try {
            eventDate = Date.valueOf(eventDateStr);
        } catch (IllegalArgumentException ex) {
            backToForm(req, resp, "Fecha inválida.", idStr, title, description, eventDateStr, eventType);
            return;
        }

        Optional<Event> evOpt = eventDAO.buscarPorId(id);
        if (evOpt.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/events?err=Evento+no+encontrado");
            return;
        }
        Event current = evOpt.get();
        if (current.getStudentId() != student.getId()) {
            resp.sendRedirect(req.getContextPath() + "/events?err=No+autorizado");
            return;
        }

        Event updated = new Event();
        updated.setId(id);
        updated.setStudentId(student.getId());
        updated.setTitle(title);
        updated.setDescription(description);
        updated.setEventDate(eventDate);
        updated.setEventType(eventType);

        boolean ok = eventDAO.update(updated);
        if (ok) {
            resp.sendRedirect(req.getContextPath() + "/events?ok=upd");
        } else {
            backToForm(req, resp, "No se pudo actualizar el evento. Intentá nuevamente.",
                    String.valueOf(id), title, description, eventDateStr, eventType);
        }
    }

    private void backToForm(HttpServletRequest req, HttpServletResponse resp, String msg, String id, String title, String description, String date, String type)
            throws ServletException, IOException {

        req.setAttribute("errorMsg", msg);
        req.setAttribute("sideActive", "edit");

        req.setAttribute("form_id", id);
        req.setAttribute("form_title", title);
        req.setAttribute("form_description", description);
        req.setAttribute("form_event_date", date);
        req.setAttribute("form_event_type", type);

        req.getRequestDispatcher(EDIT_FORM_JSP).forward(req, resp);
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
