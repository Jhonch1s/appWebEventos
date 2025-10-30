package com.evaluacion.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.evaluacion.dao.EventDAO;
import com.evaluacion.model.Event;
import com.evaluacion.model.Student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet("/api/events")
public class CalendarioApiServlet extends HttpServlet {
    private EventDAO eventDAO;

    @Override
    public void init() { eventDAO = new EventDAO(); }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json;charset=UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            try (PrintWriter out = resp.getWriter()) { out.write("[]"); }
            return;
        }
        Student s = (Student) session.getAttribute("student");

        String startStr = req.getParameter("start");
        String endStr   = req.getParameter("end");

        LocalDate start = parseToLocalDate(startStr, LocalDate.now().withDayOfMonth(1));
        LocalDate end   = parseToLocalDate(endStr,   start.plusMonths(1)); // end exclusivo


        List<Event> events;
        try {
            events = eventDAO.buscarPorEstudianteYRango(s.getId(),Date.valueOf(start),Date.valueOf(end));
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            try (PrintWriter out = resp.getWriter()) { out.write("[]"); }
            return;
        }

        try (PrintWriter out = resp.getWriter()) {
            StringBuilder sb = new StringBuilder(256 + events.size() * 64);
            sb.append('[');
            for (int i = 0; i < events.size(); i++) {
                Event ev = events.get(i);
                sb.append('{')
                        .append("\"id\":").append(ev.getId()).append(',')
                        .append("\"title\":").append(json(ev.getTitle())).append(',')
                        .append("\"start\":\"").append(ev.getEventDate()).append('"');

                sb.append('}');
                if (i < events.size() - 1) sb.append(',');
            }
            sb.append(']');
            out.write(sb.toString());
        }
    }

    private static LocalDate parseToLocalDate(String s, LocalDate fallback) {
        if (s == null || s.isBlank()) return fallback;
        try { return LocalDate.parse(s, DateTimeFormatter.ISO_DATE); }
        catch (DateTimeParseException ignore) {}
        try { return OffsetDateTime.parse(s, DateTimeFormatter.ISO_OFFSET_DATE_TIME).toLocalDate(); }
        catch (DateTimeParseException ignore) {}
        try { return LocalDateTime.parse(s, DateTimeFormatter.ISO_DATE_TIME).toLocalDate(); }
        catch (DateTimeParseException ignore) {}
        try { return Instant.parse(s).atZone(ZoneId.systemDefault()).toLocalDate(); }
        catch (DateTimeParseException ignore) {}
        return fallback;
    }

    private static String json(String s) {
        if (s == null) s = "";
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }
}
