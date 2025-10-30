package com.evaluacion.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.evaluacion.dao.EventDAO;
import com.evaluacion.model.Event;
import com.evaluacion.model.Student;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/events/delete")
public class EventEliminarServlet extends HttpServlet {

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
            resp.sendRedirect(req.getContextPath() + "/events?err=Parámetro+id+faltante");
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

        boolean ok = eventDAO.delete(id);
        if (ok) {
            resp.sendRedirect(req.getContextPath() + "/events?ok=1");
        } else {
            resp.sendRedirect(req.getContextPath() + "/events?err=No+se+pudo+eliminar");
        }
    }
}
