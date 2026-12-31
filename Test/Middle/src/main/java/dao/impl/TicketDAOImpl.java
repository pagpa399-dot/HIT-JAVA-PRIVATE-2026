package dao.impl;

import dao.DbConnection;
import dao.TicketDAO;
import model.Ticket;
import model.TicketType;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketDAOImpl implements TicketDAO {

    @Override
    public boolean existsBySeatCode(String seatCode)
            throws SQLException {

        String sql = "SELECT COUNT(*) FROM tickets WHERE seat_code = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, seatCode);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    @Override
    public void addTicket(Ticket ticket) throws SQLException {

        String sql = "INSERT INTO tickets "
                + "(seat_code, customer_name, ticket_type, "
                + "base_price, final_price) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ticket.getSeatCode());
            ps.setString(2, ticket.getCustomerName());
            ps.setString(3, ticket.getTicketType().name());
            ps.setDouble(4, ticket.getBasePrice());
            ps.setDouble(5, ticket.getFinalPrice());

            ps.executeUpdate();
        }
    }

    @Override
    public List<Ticket> findAll() throws SQLException {

        List<Ticket> tickets = new ArrayList<>();

        String sql = "SELECT * FROM tickets ORDER BY id";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Ticket ticket = new Ticket(rs.getString("id"), rs.getString("seat_code"), rs.getString("customer_name"), TicketType.valueOf(rs.getString("ticket_type")), rs.getDouble("base_price"), rs.getDouble("final_price"));

                tickets.add(ticket);
            }
        }

        return tickets;
    }
}