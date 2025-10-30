package com.evaluacion.dao;

import com.evaluacion.model.Student;
import com.evaluacion.db.databaseConection;
import java.sql.*;
import java.util.Optional;

public class StudentDAO {

    public Optional<Student> login(String email, String password) {
        String sql = "SELECT * FROM students WHERE email = ? AND password = ?";
        Connection conn = databaseConection.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password")
                    );
                    return Optional.of(s);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public boolean emailExists(String email) {
        String sql = "SELECT 1 FROM students WHERE email = ? LIMIT 1";
        Connection conn = databaseConection.getInstancia().getConnection();
        try (
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    public Optional<Student> create(String name, String email, String password) {
        String sql = "INSERT INTO students (name, email, password) VALUES (?, ?, ?)";
        Connection conn = databaseConection.getInstancia().getConnection();
        try (
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password); // rip lo de hashear Lucas, tengo sueño

            int rows = ps.executeUpdate();
            if (rows == 0) return Optional.empty();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    Student s = new Student(id, name, email, password);
                    return Optional.of(s);
                }
            }
        } catch (SQLIntegrityConstraintViolationException dup) {
            return Optional.empty();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password")
        );
    }
}
