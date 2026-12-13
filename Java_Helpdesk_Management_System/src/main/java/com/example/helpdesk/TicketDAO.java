package com.example.helpdesk;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    public void create(Ticket t) throws SQLException {
        String sql = "INSERT INTO tickets(requester,subject,category,priority,description) VALUES(?,?,?,?,?)";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.requester); ps.setString(2, t.subject);
            ps.setString(3, t.category); ps.setString(4, t.priority); ps.setString(5, t.description);
            ps.executeUpdate();
        }
    }

    public List<Ticket> find(String search) throws SQLException {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT * FROM tickets WHERE requester LIKE ? OR subject LIKE ? ORDER BY created_at DESC";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + search + "%"); ps.setString(2, "%" + search + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new Ticket(rs.getInt("id"), rs.getString("requester"),
                    rs.getString("subject"), rs.getString("category"), rs.getString("priority"),
                    rs.getString("description"), rs.getString("status"), rs.getTimestamp("created_at")));
            }
        }
        return list;
    }

    public void updateStatus(int id, String status) throws SQLException {
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE tickets SET status=? WHERE id=?")) {
            ps.setString(1, status); ps.setInt(2, id); ps.executeUpdate();
        }
    }
}
