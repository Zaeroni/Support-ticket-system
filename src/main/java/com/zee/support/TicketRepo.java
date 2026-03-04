package com.zee.support;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TicketRepo {

    public long create(Ticket t) throws SQLException {
        String sql = """
                INSERT INTO dbo.tickets (client_name, email, category, priority, status, summary, details)
                VALUES (?, ?, ?, ?, ?, ?, ?);
                """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, t.getClientName());
            ps.setString(2, t.getEmail());
            ps.setString(3, t.getCategory());
            ps.setString(4, t.getPriority());
            ps.setString(5, t.getStatus().name());
            ps.setString(6, t.getSummary());
            ps.setString(7, t.getDetails());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getLong(1);
            }
        }
        return -1;
    }

    public List<Ticket> listAll() throws SQLException {
        String sql = """
                SELECT id, client_name, email, category, priority, status, summary, details,
                       created_at, updated_at, closed_at
                FROM dbo.tickets
                ORDER BY id DESC;
                """;

        List<Ticket> out = new ArrayList<>();
        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) out.add(mapRow(rs));
        }
        return out;
    }

    public Ticket findById(long id) throws SQLException {
        String sql = """
                SELECT id, client_name, email, category, priority, status, summary, details,
                       created_at, updated_at, closed_at
                FROM dbo.tickets
                WHERE id = ?;
                """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public boolean updateStatus(long id, Status newStatus) throws SQLException {
        String sql = """
                UPDATE dbo.tickets
                SET status = ?,
                    updated_at = SYSUTCDATETIME()
                WHERE id = ?;
                """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus.name());
            ps.setLong(2, id);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean closeTicket(long id) throws SQLException {
        String sql = """
                UPDATE dbo.tickets
                SET status = 'CLOSED',
                    updated_at = SYSUTCDATETIME(),
                    closed_at = SYSUTCDATETIME()
                WHERE id = ?;
                """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() == 1;
        }
    }

    private Ticket mapRow(ResultSet rs) throws SQLException {
        Ticket t = new Ticket();
        t.setId(rs.getLong("id"));
        t.setClientName(rs.getString("client_name"));
        t.setEmail(rs.getString("email"));
        t.setCategory(rs.getString("category"));
        t.setPriority(rs.getString("priority"));

        String statusStr = rs.getString("status");
        t.setStatus(Status.valueOf(statusStr));

        t.setSummary(rs.getString("summary"));
        t.setDetails(rs.getString("details"));

        Timestamp created = rs.getTimestamp("created_at");
        Timestamp updated = rs.getTimestamp("updated_at");
        Timestamp closed = rs.getTimestamp("closed_at");

        t.setCreatedAt(created == null ? null : created.toLocalDateTime());
        t.setUpdatedAt(updated == null ? null : updated.toLocalDateTime());
        t.setClosedAt(closed == null ? null : closed.toLocalDateTime());

        return t;
    }
}