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
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Don hang khong hop le");
        }
        if (order.getId() == null || order.getId().isBlank()) {
            throw new IllegalArgumentException("Ma don hang khong duoc trong");
        }
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0");
        }
        if (order.getCustomer() == null || order.getProduct() == null) {
            throw new IllegalArgumentException("Khach hang hoac san pham khong hop le");
        }
        if (order.getQuantity() > order.getProduct().getStock()) {
            throw new IllegalArgumentException("So luong vuot ton kho");
        }
        for (Order current : orders) {
            if (current.getId().equalsIgnoreCase(order.getId())) {
                throw new IllegalArgumentException("Ma don hang da ton tai" + order.getId());
            }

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
            throw new IllegalArgumentException("Khong tim thay ma hang: " + id);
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
                String newId = sc.nextLine();

                if(newId.isBlank()){
                    throw new IllegalArgumentException("Ma don hang khong de trong");
                }

                for (Order order : orders) {
                    if (order != updateOrder &&
                            order.getId().equalsIgnoreCase(newId)) {
                        throw new IllegalArgumentException("Ma don hang da ton tai");
                    }
                }

                updateOrder.setId(newId);
                break;

            case 2:
                System.out.print("Mã khách hàng mới: ");
                String cId = sc.nextLine();

                System.out.print("Tên khách hàng mới: ");
                String cName = sc.nextLine();

                System.out.print("Số điện thoại mới: ");
                String cPhone = sc.nextLine();

                if (cId.isBlank() || cName.isBlank()) {
                    throw new IllegalArgumentException("Thong tin khach hang khong hop le");
                }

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

                if (pId.isBlank() || pName.isBlank() ||
                        pPrice < 0 || pStock < 0) {
                    throw new IllegalArgumentException("Thong tin san pham khong hop le");
                }

                updateOrder.setProduct(new GeneralProduct(pId, pName, pPrice, pStock));
                break;

            case 4:
                System.out.print("Nhập số lượng mới: ");
                int newQty = Integer.parseInt(sc.nextLine());
                if (newQty <= 0) {
                    throw new IllegalArgumentException("So luong phai lon hon 0");
                }

                if (newQty > updateOrder.getProduct().getStock()) {
                    throw new IllegalArgumentException("So luong vuot ton kho");
                }

                updateOrder.setQuantity(newQty);
                break;

            default:
                throw new IllegalArgumentException("Lua chon khong hop le");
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
            throw new IllegalArgumentException("Không tìm thấy đơn hàng có mã: " + id);
    }

    @Override
    public List<Order> getOrders() {
        return orders;
    }
}
