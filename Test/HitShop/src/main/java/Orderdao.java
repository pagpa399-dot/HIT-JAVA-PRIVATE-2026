import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Orderdao{

    private CustomerDao customerDAO = new CustomerDao();
    private ProductDao productDAO = new ProductDao();

    public void addOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders(id, customer_id, product_id, quantity) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, order.getId());
            ps.setString(2, order.getCustomer().getId());
            ps.setString(3, order.getProduct().getId());
            ps.setInt(4, order.getQuantity());

            ps.executeUpdate();
        }
    }

    public Order findById(String id) throws SQLException {
        String sql = "SELECT * FROM orders WHERE id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return createOrder(rs);
                }
            }
        }

        return null;
    }

    public List<Order> findAll() throws SQLException {
        List<String> ids = new ArrayList<>();
        List<Order> orders = new ArrayList<>();

        String sql = "SELECT id FROM orders";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ids.add(rs.getString("id"));
            }
        }

        for (String id : ids) {
            Order order = findById(id);

            if (order != null) {
                orders.add(order);
            }
        }

        return orders;
    }

    public void updateOrder(String oldId, Order order) throws SQLException {
        String sql = "UPDATE orders SET id = ?, customer_id = ?, "
                + "product_id = ?, quantity = ? WHERE id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, order.getId());
            ps.setString(2, order.getCustomer().getId());
            ps.setString(3, order.getProduct().getId());
            ps.setInt(4, order.getQuantity());
            ps.setString(5, oldId);

            ps.executeUpdate();
        }
    }

    public void deleteOrder(String id) throws SQLException {
        String sql = "DELETE FROM orders WHERE id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            ps.executeUpdate();
        }
    }

    private Order createOrder(ResultSet rs) throws SQLException {
        String id = rs.getString("id");
        String customerId = rs.getString("customer_id");
        String productId = rs.getString("product_id");
        int quantity = rs.getInt("quantity");

        Customer customer = customerDAO.findById(customerId);
        Product product = productDAO.findById(productId);

        return new Order(id, customer, product, quantity);
    }
}

