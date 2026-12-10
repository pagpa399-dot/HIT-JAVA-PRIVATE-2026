import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {

    private Orderdao orderDAO = new Orderdao();
    private Scanner sc;

    public OrderServiceImpl(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public void addOrder(Order order) throws SQLException {
        if (order == null) {
            throw new IllegalArgumentException("Don hang khong duoc rong!");
        }

        if (order.getId() == null || order.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Ma don hang khong hop le!");
        }

        if (order.getCustomer() == null || order.getProduct() == null) {
            throw new IllegalArgumentException("Khach hang va san pham khong duoc rong!");
        }

        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }

        if (order.getQuantity() > order.getProduct().getStock()) {
            throw new IllegalArgumentException("Khong du hang trong kho!");
        }

        if (orderDAO.findById(order.getId()) != null) {
            throw new IllegalArgumentException("Ma don hang da ton tai!");
        }

        orderDAO.addOrder(order);

        System.out.println("Them don hang thanh cong!");
    }

    @Override
    public void printOrders() throws SQLException {
        List<Order> orders = orderDAO.findAll();

        if (orders.isEmpty()) {
            System.out.println("Danh sach don hang rong!");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) throws SQLException {
        Order order = orderDAO.findById(id);

        if (order == null) {
            throw new IllegalArgumentException("Khong tim thay don hang!");
        }

//        Hitshop.updateOrderDetails(order);

        orderDAO.updateOrder(id, order);

        System.out.println("Cap nhat don hang thanh cong!");
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        Order order = orderDAO.findById(id);

        if (order == null) {
            throw new IllegalArgumentException("Khong tim thay don hang!");
        }

        orderDAO.deleteOrder(id);

        System.out.println("Xoa don hang thanh cong!");
    }

    @Override
    public List<Order> getOrders() throws SQLException {
        return orderDAO.findAll();
    }
}
