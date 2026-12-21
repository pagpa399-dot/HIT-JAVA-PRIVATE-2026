package service;

import dto.OrderDTO;
import dto.CustomerDTO;
import dto.ProductDTO;
import model.Order;

import java.sql.SQLException;
import java.util.List;
import java.io.IOException;

public interface OrderService {

    void addOrder(OrderDTO orderDTO) throws SQLException;

    List<Order> getOrders() throws SQLException;

    void updateOrderId(String id, String newId) throws SQLException;

    void updateOrderCustomer(String id, CustomerDTO customerDTO) throws SQLException;

    void updateOrderProduct(String id, ProductDTO productDTO) throws SQLException;

    void updateOrderQuantity(String id, int quantity) throws SQLException;

    void deleteOrder(String id) throws SQLException;

    void saveOrdersToFile() throws SQLException, IOException;

    List<String> readOrdersFromFile() throws IOException;
}

