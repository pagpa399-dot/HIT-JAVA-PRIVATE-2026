package controller;

import dto.OrderDTO;
import dto.CustomerDTO;
import dto.ProductDTO;
import model.Order;
import service.OrderService;
import service.impl.OrderServiceImpl;
import java.sql.SQLException;
import java.io.IOException;
import java.util.List;

public class OrderController {
    private OrderService orderService;

    public OrderController() {
        orderService = new OrderServiceImpl();
    }

    public String addOrder(OrderDTO orderDTO) {
        try {
            orderService.addOrder(orderDTO);
            return "Them thanh cong";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String getOrderList() {
        try {
            List<Order> orders = orderService.getOrders();

            if (orders.isEmpty()) {
                return "Danh sach rong";
            }

            StringBuilder result = new StringBuilder();

            for (Order order : orders) {
                result.append(order.toString()).append(" ");
            }

            return result.toString();

        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String updateOrderId(String id, String newId) {
        try {
            orderService.updateOrderId(id, newId);
            return "Da sua";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String updateOrderCustomer(String id, CustomerDTO customerDTO) {
        try {
            orderService.updateOrderCustomer(id, customerDTO);
            return "Da sua";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String updateOrderProduct(String id, ProductDTO productDTO) {
        try {
            orderService.updateOrderProduct(id, productDTO);
            return "Da sua";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String updateOrderQuantity(String id, int quantity) {
        try {
            orderService.updateOrderQuantity(id, quantity);
            return "Da sua";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String deleteOrder(String id) {
        try {
            orderService.deleteOrder(id);
            return "Da xoa";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }

    public String saveOrders() {
        try {
            orderService.saveOrdersToFile();
            return "Luu thanh cong";
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        } catch (IOException e) {
            return "Loi ghi: " + e.getMessage();
        }
    }

    public String readOrders() {
        try {
            List<String> lines = orderService.readOrdersFromFile();

            if (lines.isEmpty()) {
                return "File khong co don hang.";
            }

            return String.join(" ", lines);

        } catch (IOException e) {
            return "Loi: " + e.getMessage();
        }
    }
}
