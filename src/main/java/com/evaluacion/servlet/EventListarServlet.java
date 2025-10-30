package com.evaluacion.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.evaluacion.dao.EventDAO;
import com.evaluacion.model.Event;
import com.evaluacion.model.Student;

import java.io.IOException;
import java.util.List;

@WebServlet("/events")
public class EventListarServlet extends HttpServlet {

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

        Student s = (Student) session.getAttribute("student");
        System.out.println(s.getId());
        List<Event> events = eventDAO.buscarPorEstudiante(s.getId());

        req.setAttribute("events", events);
        req.setAttribute("sideActive", "list");

        req.getRequestDispatcher("/pages/listar.jsp").forward(req, resp);
    }
}
