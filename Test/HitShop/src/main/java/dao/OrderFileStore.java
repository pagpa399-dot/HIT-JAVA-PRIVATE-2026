package dao;

import model.Order;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class OrderFileStore {

    private static final String FILE_NAME = "orders.txt";

    // Lưu danh sách đơn hàng vào file
    public void saveOrders(List<Order> orders) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(FILE_NAME),
                StandardCharsets.UTF_8)) {

            for (Order order : orders) {

                String line = order.getId() + "|"
                        + order.getCustomer().getId() + "|"
                        + order.getProduct().getId() + "|"
                        + order.getQuantity();

                writer.write(line);
                writer.newLine();
            }
        }
    }

    // Đọc danh sách đơn hàng từ file
    public List<String> readOrders() throws IOException {

        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(FILE_NAME),
                StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        return lines;
    }
}
