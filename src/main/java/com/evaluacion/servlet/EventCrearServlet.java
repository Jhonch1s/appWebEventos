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

@WebServlet(urlPatterns = {"/events/new", "/events/create"})
public class EventCrearServlet extends HttpServlet {

    private static final String FORM_JSP = "/pages/alta.jsp";
    private EventDAO eventDAO;

    @Override
    public void init() {
        eventDAO = new EventDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Sesión requerida
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.setAttribute("sideActive", "create");
        req.getRequestDispatcher(FORM_JSP).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        Student s = (Student) session.getAttribute("student");

        String title = trim(req.getParameter("title"));
        String description = trim(req.getParameter("description"));
        String eventDateStr = trim(req.getParameter("event_date"));
        String eventType = trim(req.getParameter("event_type"));

        if (title.isEmpty() || eventDateStr.isEmpty() || eventType.isEmpty()) {
            setErroryVuelve(req, resp, "Completá los campos obligatorios (título, fecha, tipo).");
            return;
        }

        Date eventDate;
        try {
            eventDate = Date.valueOf(eventDateStr);
        } catch (IllegalArgumentException e) {
            setErroryVuelve(req, resp, "Fecha inválida.");
            return;
        }

        Event ev = new Event(s.getId(), title, description, eventDate, eventType);
        Optional<Event> created = eventDAO.create(ev);

        if (created.isPresent()) {
            resp.sendRedirect(req.getContextPath() + "/events/create");
        } else {
            setErroryVuelve(req, resp, "No se pudo crear el evento. Verificá los datos.");
        }
    }

    private void setErroryVuelve(HttpServletRequest req, HttpServletResponse resp, String msg)
            throws ServletException, IOException {
        req.setAttribute("errorMsg", msg);
        req.setAttribute("sideActive", "create");
        req.setAttribute("form_title", trim(req.getParameter("title")));
        req.setAttribute("form_description", trim(req.getParameter("description")));
        req.setAttribute("form_event_date", trim(req.getParameter("event_date")));
        req.setAttribute("form_event_type", trim(req.getParameter("event_type")));
        req.getRequestDispatcher(FORM_JSP).forward(req, resp);
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
