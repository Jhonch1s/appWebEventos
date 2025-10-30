package com.evaluacion.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.evaluacion.dao.StudentDAO;
import com.evaluacion.model.Student;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/pages/registro.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = trim(req.getParameter("name"));
        String email = trim(req.getParameter("email"));
        String password = trim(req.getParameter("password"));
        String password2 = trim(req.getParameter("password2"));

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || password2.isEmpty()) {
            req.setAttribute("errorMsg", "Todos los campos son obligatorios.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
            return;
        }
        if (!password.equals(password2)) {
            req.setAttribute("errorMsg", "Las contraseñas no coinciden.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
            return;
        }

        if (studentDAO.emailExists(email)) {
            req.setAttribute("errorMsg", "Ese correo ya está registrado.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
            return;
        }

        Optional<Student> created = studentDAO.create(name, email, password); // TODO: hashear password en producción
        if (created.isPresent()) {
            resp.sendRedirect(req.getContextPath() + "/login");
        } else {
            req.setAttribute("errorMsg", "No se pudo crear la cuenta. Intenta nuevamente.");
            req.getRequestDispatcher("/registro.jsp").forward(req, resp);
        }
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
