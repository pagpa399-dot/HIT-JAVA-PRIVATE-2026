import controller.TicketController;
import dao.TicketDAO;
import dao.impl.TicketDAOImpl;
import service.TicketService;
import service.impl.TicketServiceImpl;

import java.util.Scanner;

public class CinemaHit {

    public static TicketController ticketController;

    public static void main(String[] args) {

        TicketDAO ticketDAO = new TicketDAOImpl();

        TicketService ticketService = new TicketServiceImpl(ticketDAO);

        ticketController = new TicketController(ticketService);

        Scanner sc = new Scanner(System.in);

        while (true) {
//            System.out.println();
            System.out.println("===== CINEMA HIT =====");
            System.out.println("1. Đặt vé");
            System.out.println("2. Xem danh sách vé và doanh thu");
            System.out.println("0. Thoát");

            System.out.print("Chọn chức năng: ");
            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        bookTicket(sc);
                        break;
                    case 2:
                        System.out.println(ticketController.showTickets());
                        break;
                    case 0:
                        System.out.println("Thoát");
                        return;
                    default:
                        System.out.println("Chức năng không hợp lệ");
                }
            }catch (NumberFormatException e) {
                System.out.println("Vui longf nhập số");
                continue;
            }catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void bookTicket(Scanner sc) {

        System.out.print("Nhập mã ghế: ");
        String seatCode = sc.nextLine();

        System.out.print("Nhập tên khách hàng: ");
        String customerName = sc.nextLine();

        System.out.print("Nhập loại vé: ");
        String ticketType = sc.nextLine();

        System.out.print("Nhập giá vé gốc: ");
        String basePrice = sc.nextLine();

        String result = ticketController.bookTicket(seatCode, customerName, ticketType, basePrice);

        System.out.println(result);
    }
}
