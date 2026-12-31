package service;

import model.Ticket;

import java.sql.SQLException;
import java.util.List;

public interface TicketService {

    void bookTicket(String seatCode, String customerName, String ticketType, String basePrice) throws SQLException;

    List<Ticket> getAllTickets() throws SQLException;

    double calculateRevenue() throws SQLException;
}
