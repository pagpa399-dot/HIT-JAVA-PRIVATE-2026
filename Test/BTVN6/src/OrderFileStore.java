
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class OrderFileStore {

    private static final String FILE_NAME = "orders.txt";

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
            System.out.println("Lưu danh sách đơn hàng thành công.");

        }catch (IOException e) {
            System.out.println("Không thể ghi file.");
        }

    }
    public void readOrders() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(FILE_NAME),
                StandardCharsets.UTF_8)) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Đọc file thất bại: " + e.getMessage());
        }
    }
}

