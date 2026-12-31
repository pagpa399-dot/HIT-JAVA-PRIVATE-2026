package dao;

import model.Ticket;
import java.sql.SQLException;
import java.util.List;

public interface TicketDAO{

    boolean existsBySeatCode(String seatCode) throws SQLException;

    void addTicket(Ticket ticket) throws SQLException;

    List<Ticket> findAll() throws SQLException;
}
