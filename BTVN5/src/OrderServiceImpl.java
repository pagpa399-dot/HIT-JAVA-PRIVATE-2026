import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private List<Order> orders = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);
    public OrderServiceImpl(Scanner sc){
        this.sc = sc;
    }

    @Override
    public void addOrder(Order order){
        if(order == null){
            System.out.println("Đơn hàng không hợp lệ");
            return;
        }
        orders.add(order);
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách order trống.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id){
        Order updateOrder = null;
        for(Order order : orders){
            if(order.getId().equalsIgnoreCase(id)){
                updateOrder = order;
                break;
            }
        }

        if(updateOrder == null){
            System.out.println("Không tìm thấy đơn hàng có mã: " + id);
            return;
        }

        System.out.println("--- Cập nhật đơn hàng ---");
        System.out.println("1. Đổi mã đơn hàng");
        System.out.println("2. Đổi thông tin khách hàng");
        System.out.println("3. Đổi sản phẩm");
        System.out.println("4. Đổi số lượng");
        System.out.print("Chọn mục cần sửa: ");

        int option = Integer.parseInt(sc.nextLine());

        switch (option) {
            case 1:
                System.out.print("Nhập mã đơn hàng mới: ");
                updateOrder.setId(sc.nextLine());
                break;

            case 2:
                System.out.print("Mã khách hàng mới: ");
                String cId = sc.nextLine();
                System.out.print("Tên khách hàng mới: ");
                String cName = sc.nextLine();
                System.out.print("Số điện thoại mới: ");
                String cPhone = sc.nextLine();

                updateOrder.setCustomer(new Customer(cId, cName, cPhone));
                break;

            case 3:
                System.out.print("Mã sản phẩm mới: ");
                String pId = sc.nextLine();
                System.out.print("Tên sản phẩm mới: ");
                String pName = sc.nextLine();
                System.out.print("Giá mới: ");
                double pPrice = Double.parseDouble(sc.nextLine());
                System.out.print("Số lượng tồn kho: ");
                int pStock = Integer.parseInt(sc.nextLine());

                updateOrder.setProduct(new GeneralProduct(pId, pName, pPrice, pStock));
                break;

            case 4:
                System.out.print("Nhập số lượng mới: ");
                int newQty = Integer.parseInt(sc.nextLine());
                if (newQty <= 0) {
                    System.out.println("Số lượng phải lớn hơn 0");
                    return;
                }
                updateOrder.setQuantity(newQty);
                break;

            default:
                System.out.println("Lựa chọn sai");
                return;
        }

        System.out.println("Đã cập nhật đơn hàng");
    }

    @Override
    public void deleteOrder(String id) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equalsIgnoreCase(id)) {
                orders.remove(i);
                System.out.println("Đã xóa đơn hàng");
                return;
            }
        }
        System.out.println("Không tìm thấy đơn hàng có mã: " + id);
    }
}
