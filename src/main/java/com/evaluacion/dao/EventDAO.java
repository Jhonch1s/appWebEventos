package com.evaluacion.dao;


import com.evaluacion.db.databaseConection;
import com.evaluacion.model.Event;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EventDAO {

    public Optional<Event> create(Event e) {
        final String sql = "INSERT INTO events (student_id, title, description, event_date, event_type) " +
                "VALUES (?, ?, ?, ?, ?)";
        Connection cn = databaseConection.getInstancia().getConnection();
        try (
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, e.getStudentId());
            ps.setString(2, e.getTitle());
            ps.setString(3, e.getDescription());
            ps.setDate(4, e.getEventDate());
            ps.setString(5, e.getEventType());

            int rows = ps.executeUpdate();
            if (rows == 0) return Optional.empty();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    e.setId(keys.getInt(1));
                    return Optional.of(e);
                }
            }
        } catch (SQLIntegrityConstraintViolationException fk) {
            // student_id inexistente o constraint violada
            return Optional.empty();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return Optional.empty();
    }

    public boolean delete(int id) {
        final String sql = "DELETE FROM events WHERE id = ?";
        Connection cn = databaseConection.getInstancia().getConnection();
        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean update(Event e) {
        final String sql = "UPDATE events SET student_id = ?, title = ?, description = ?, " +
                "event_date = ?, event_type = ? WHERE id = ?";
        Connection cn = databaseConection.getInstancia().getConnection();
        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, e.getStudentId());
            ps.setString(2, e.getTitle());
            ps.setString(3, e.getDescription());
            ps.setDate(4, e.getEventDate());
            ps.setString(5, e.getEventType());
            ps.setInt(6, e.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException fk) {
            // student_id no válido u otra constraint
            return false;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public Optional<Event> buscarPorId(int id) {
        final String sql = "SELECT * FROM events WHERE id = ?";
        Connection cn = databaseConection.getInstancia().getConnection();
        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return Optional.empty();
    }

    public List<Event> buscarPorEstudiante(int studentId) {
        final String sql = "SELECT * FROM events WHERE student_id = ? " +
                "ORDER BY event_date DESC, id DESC";
        List<Event> out = new ArrayList<>();
        Connection cn = databaseConection.getInstancia().getConnection();
        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(mapRow(rs));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return out;
    }


    public List<Event> buscarPorEstudianteYRango(int studentId, Date fromInclusive, Date toExclusive) {
        final String sql = "SELECT * FROM events " +
                "WHERE student_id = ? AND event_date >= ? AND event_date < ? " +
                "ORDER BY event_date ASC, id ASC";
        List<Event> out = new ArrayList<>();
        Connection cn = databaseConection.getInstancia().getConnection();
        try (
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setDate(2, fromInclusive);
            ps.setDate(3, toExclusive);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(mapRow(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return out;
    }

    private Event mapRow(ResultSet rs) throws SQLException {
        Event e = new Event();
        e.setId(rs.getInt("id"));
        e.setStudentId(rs.getInt("student_id"));
        e.setTitle(rs.getString("title"));
        e.setDescription(rs.getString("description"));
        e.setEventDate(rs.getDate("event_date")); // java.sql.Date
        e.setEventType(rs.getString("event_type"));
        return e;
    }
}
