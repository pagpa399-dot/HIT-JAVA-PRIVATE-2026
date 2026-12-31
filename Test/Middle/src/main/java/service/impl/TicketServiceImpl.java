package service.impl;

import dao.TicketDAO;
import model.Ticket;
import model.TicketType;
import service.TicketService;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class TicketServiceImpl implements TicketService {

    private TicketDAO ticketDAO;

    public TicketServiceImpl(TicketDAO ticketDAO) {
        this.ticketDAO = ticketDAO;
    }

    @Override
    public void bookTicket(String seatCode, String customerName, String ticketType, String basePrice) throws SQLException {

        if (seatCode == null || seatCode.isBlank()) {
            throw new IllegalArgumentException("Mã ghê skhoong trống");
        }

        seatCode = seatCode.trim().toUpperCase(Locale.ROOT);

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Tên khách hàng không bỏ trống");
        }

        customerName = customerName.trim();

        double price;

        try {
            price = Double.parseDouble(basePrice.trim());

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Giá vé khong hợp lệ");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Gia vé phải lớn hơn 0");
        }

        TicketType type;

        try {
            type = TicketType.valueOf(ticketType.trim().toUpperCase(Locale.ROOT));

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Loại vé không tôn ftai");
        }

        if (ticketDAO.existsBySeatCode(seatCode)) {
            throw new IllegalArgumentException("Ghế " + seatCode + " đã được đặt");
        }

        Ticket ticket = new Ticket(seatCode, customerName, type, price);

        ticketDAO.addTicket(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() throws SQLException {
        return ticketDAO.findAll();
    }

    @Override
    public double calculateRevenue() throws SQLException {

        List<Ticket> tickets = ticketDAO.findAll();

        double total = 0;

        for (int i = 0; i < tickets.size(); i++) {
            total += tickets.get(i).getFinalPrice();
        }

        return total;
    }
}
