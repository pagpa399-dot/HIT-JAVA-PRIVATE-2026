package controller;

import model.Ticket;
import service.TicketService;

import java.sql.SQLException;
import java.util.List;

public class TicketController {

    private TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public String bookTicket(String seatCode, String customerName, String ticketType, String basePrice) {

        try {
            ticketService.bookTicket(seatCode, customerName, ticketType, basePrice);
            return "Đặt vé thành công!";

        } catch (IllegalArgumentException e) {
            return e.getMessage();

        } catch (SQLException e) {
            return "Lỗi: " + e.getMessage();
        }
    }

    public String showTickets() {

        try {
            List<Ticket> tickets = ticketService.getAllTickets();

            if (tickets.isEmpty()) {
                return "Chưa có vé nào được đặt";
            }

            String result = "===== DANH SÁCH VÉ =====\n";

            for (int i = 0; i < tickets.size(); i++) {
                result += tickets.get(i).toString() + "\n" ;
            }

            double revenue = ticketService.calculateRevenue();

            result += "Tổng doanh thu: " + revenue;

            return result;

        } catch (SQLException e) {

            return "Lỗi: " + e.getMessage();
        }
    }
}
