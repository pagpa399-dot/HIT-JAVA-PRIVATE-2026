import java.util.Scanner;
import java.io.IOException;
import java.sql.SQLException;

public class Hitshop {

    public static final Scanner sc = new Scanner(System.in);

    public static ProductService pService = new ProductServiceImpl();
    public static OrderService oService = new OrderServiceImpl(sc);

    public static CustomerDao customerDao = new CustomerDao();
    public static ProductDao productDao = new ProductDao();

    private static OrderFileStore fileStore = new OrderFileStore();

    public static void main(String[] args) {

//        pService.addProduct(new GeneralProduct("P01", "Áo thun", 150000, 20));
//        pService.addProduct(new GeneralProduct("P02", "Bình nước", 50000, 10));

        try {
            if (productDao.findById("P01") == null) {
                pService.addProduct(
                        new GeneralProduct("P01", "Áo thun", 150000, 20)
                );
            }

            if (productDao.findById("P02") == null) {
                pService.addProduct(
                        new GeneralProduct("P02", "Bình nước", 50000, 10)
                );
            }
        } catch (SQLException e) {
            System.out.println("Loi ket noi: " + e.getMessage());
            return;
        }

        // menu cần có thêm order (mọi thứ là nhập từ bàn phím)
        while (true) {
            System.out.println();
            System.out.println("===== HITSHOP - QUẢN LÝ ĐƠN HÀNG =====");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Xem danh sách đơn hàng");
            System.out.println("3. Sửa đơn hàng theo ID");
            System.out.println("4. Xóa đơn hàng theo ID");
            System.out.println("5. Kiểm tra giá sản phẩm");
            System.out.println("6. Thanh toán đơn hàng");
            System.out.println("7. Lưu danh sách đơn hàng ra file");
            System.out.println("8. Đọc danh sách đơn hàng từ file");

            System.out.println("0. Thoát");

            System.out.print("Chọn chức năng: ");
            int choice;

            try{
                choice = Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("Lua chon phai la so nguyen");
                continue;
            }


            switch (choice) {
                case 1:
                    try{
                        addOrder();
                    } catch(NumberFormatException e){
                        System.out.println("Du lieu phai dung dinh dang");
                    } catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    } catch(SQLException e){
                        System.out.println("Loi MySQL" + e.getMessage());
                    }
                    break;
                case 2:
                    printOrders();
                    break;
                case 3:
                    try{
                        updateOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch(SQLException e){
                        System.out.println("Loi MySQL" + e.getMessage());
                    }
                    break;
                case 4:
                    try{
                        deleteOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch(SQLException e){
                        System.out.println("Loi MySQL" + e.getMessage());
                    }
                    break;
                case 5:
                    try{
                        checkProduct();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch(SQLException e){
                        System.out.println("Loi MySQL" + e.getMessage());
                    }
                    break;
                case 6:
                    payOrder();
                    break;
                case 7:
                    try{
                        fileStore.saveOrders(oService.getOrders());
                        System.out.println("Luu danh sach don hang thanh cong");
                    } catch (IOException e) {
                        System.out.println("Khong the ghi file");
                    } catch(SQLException e){
                        System.out.println("Loi MySQL" + e.getMessage());
                    }
                    break;
                case 8:
                    try{
                        fileStore.readOrders();
                    } catch (IOException e) {
                        System.out.println("Khong the doc file: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Chức năng không hợp lệ");
            }
        }
    }


    private static void addOrder() throws SQLException {

        System.out.print("Nhập mã đơn hàng: ");
        String orderId = sc.nextLine();


        System.out.println("=== Nhập thông tin khách hàng ===");
        System.out.print("Nhập mã khách hàng: ");
        String customerId = sc.nextLine();
        System.out.print("Nhập tên khách hàng: ");
        String customerName = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String customerPhone = sc.nextLine();

        System.out.println("=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn của bạn: ");
        int select = Integer.parseInt(sc.nextLine());

        Product product = null;

        System.out.print("Nhập mã sản phẩm: ");
        String productId = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        String productName = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        double productPrice = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập tồn kho: ");
        int productStock = Integer.parseInt(sc.nextLine());

        switch(select){
            case 1:
                product = new GeneralProduct(productId, productName, productPrice, productStock);
                break;
            case 2:
                System.out.println("Nhập tên tác giả: ");
                String author = sc.nextLine();
                product = new Book(productId, productName, productPrice, productStock, author);
                break;
            case 3:
                System.out.println("Nhập thương hiệu bánh: ");
                String brand = sc.nextLine();
                product = new Cake(productId, productName, productPrice, productStock, brand);
                break;
            default:
                throw new IllegalArgumentException("San pham khong hop le");
        }


// ĐÃ SỬA: Kiểm tra sản phẩm trong MySQL
        Product oldProduct = productDao.findById(productId);

        if (oldProduct == null) {
            pService.addProduct(product);
        } else {
            product = oldProduct;
        }

        Customer oldCustomer = customerDao.findById(customerId);

        Customer customer;

        if (oldCustomer == null) {
            customer = new Customer(customerId, customerName, customerPhone);
            customerDao.addCustomer(customer);
        } else {
            customer = oldCustomer;
        }

        System.out.print("Nhập số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());

        Order order = new Order(orderId, customer, product, quantity);

        oService.addOrder(order);

    }

    private static void printOrders() {
        try {
            oService.printOrders();
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

//        if (orders.isEmpty()) {
//            System.out.println("Danh sách đơn hàng trống!");
//            return;
//        }
//
//        for (Order order : orders) {
//            System.out.println(order.toString());
//        }
//    }

    private static void deleteOrder() throws SQLException{
        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String orderId = sc.nextLine();

        oService.deleteOrder(orderId);
    }

//        for (Order order : orders) {
//            if (order.getId().equals(orderId)) {
//                orders.remove(order);
//                System.out.println("Xóa đơn hàng thành công!");
//                return;
//            }
//        }
//        System.out.println("Không tìm thấy đơn hàng!");
//    }

    private static void updateOrder() throws SQLException {
        System.out.print("Nhập mã đơn hàng cần sửa: ");
        String orderId = sc.nextLine();

        oService.updateOrder(orderId);
    }

//        Order orderUpdate = null;
//
//        for (Order order : orders) {
//            if (order.getId().equals(orderId)) {
//                orderUpdate = order;
//                break;
//            }
//        }
//
//        if (orderUpdate == null) {
//            System.out.println("Không tìm thấy đơn hàng!");
//            return;
//        }
//
//        System.out.println("=== Chọn thông tin cần sửa ===");
//        System.out.println("1. Sửa ID đơn hàng");
//        System.out.println("2. Sửa Customer");
//        System.out.println("3. Sửa Product");
//        System.out.println("4. Sửa số lượng mua");
//        System.out.print("Nhập lựa chọn: ");
//
//        int choice = Integer.parseInt(sc.nextLine());
//
//        switch (choice) {
//            case 1:
//                System.out.print("Nhập ID mới: ");
//                String newId = sc.nextLine();
//
//                orderUpdate.setId(newId);
//                break;
//
//            case 2:
//                System.out.println("=== Nhập thông tin khách hàng ===");
//                System.out.print("Nhập mã khách hàng: ");
//                String customerId = sc.nextLine();
//                System.out.print("Nhập tên khách hàng: ");
//                String customerName = sc.nextLine();
//                System.out.print("Nhập số điện thoại: ");
//                String customerPhone = sc.nextLine();
//
//                Customer customer = new Customer(customerId, customerName, customerPhone);
//
//                orderUpdate.setCustomer(customer);
//                break;
//
//            case 3:
//                System.out.println("=== Chọn loại sản phẩm mới ===");
//                System.out.println("1. Product - Sản phẩm thông thường");
//                System.out.println("2. Book - Sách");
//                System.out.println("3. Cake - Bánh");
//                System.out.print("Lựa chọn của bạn: ");
//                int select = Integer.parseInt(sc.nextLine());
//
//                System.out.println("=== Nhập thông tin sản phẩm ===");
//                System.out.print("Nhập mã sản phẩm: ");
//                String productId = sc.nextLine();
//                System.out.print("Nhập tên sản phẩm: ");
//                String productName = sc.nextLine();
//                System.out.print("Nhập giá sản phẩm: ");
//                double productPrice = Double.parseDouble(sc.nextLine());
//                System.out.print("Nhập tồn kho: ");
//                int productStock = Integer.parseInt(sc.nextLine());
//
//                Product newProduct;
//                switch (select) {
//                    case 1:
//                        newProduct = new Product(productId, productName, productPrice, productStock);
//                        break;
//                    case 2:
//                        System.out.print("Nhập tên tác giả: ");
//                        String author = sc.nextLine();
//                        newProduct = new Book(productId, productName, productPrice, productStock, author);
//                        break;
//                    case 3:
//                        System.out.print("Nhập thương hiệu bánh: ");
//                        String brand = sc.nextLine();
//                        newProduct = new Cake(productId, productName, productPrice, productStock, brand);
//                        break;
//                    default:
//                        System.out.println("Lựa chọn không hợp lệ!");
//                        return;
//                }
//
//                if (orderUpdate.getQuantity() > newProduct.getStock()) {
//                    System.out.println("Số lượng hiện tại trong đơn vượt tồn kho sản phẩm mới!");
//                    return;
//                }
//
//                orderUpdate.setProduct(newProduct);
//
//                boolean foundInProducts = false;
//                for (int i = 0; i < pS.size(); i++) {
//                    if (products.get(i).getId().equalsIgnoreCase(productId)) {
//                        products.set(i, newProduct);
//                        foundInProducts = true;
//                        break;
//                    }
//                }
//                if (!foundInProducts) {
//                    products.add(newProduct);
//                }
//                break;
//
//            case 4:
//                System.out.print("Nhập số lượng mua mới: ");
//                int quantity = Integer.parseInt(sc.nextLine());
//
//                orderUpdate.setQuantity(quantity);
//                break;
//
//            default:
//                System.out.println("Lựa chọn không hợp lệ!");
//                return;
//        }
//
//        System.out.println("Sửa đơn hàng thành công!");
//    }

    private static void checkProduct() throws SQLException{
        System.out.println("Nhập mã sản phẩm cần kiểm tra: ");
        String id = sc.nextLine();

        Product found = pService.findById(id);

//        if(found == null){
//            System.out.println("Không thấy");
//            return;
//        }

        if (found.isExpensive()) {
            System.out.println("Sản phẩm " + found.getName() + " đắt");
        } else {
            System.out.println("Sản phẩm " + found.getName() + " không đắt");
        }
    }

    private static void payOrder(){
        System.out.println("Nhập mã cần thanh toán: ");
        String orderId = sc.nextLine();

        System.out.println("--Chọn hình thức");
        System.out.println("1. MoMo");
        System.out.println("2. HITBank");
        System.out.println("Lựa chọn của bạn: ");
        int choice = Integer.parseInt(sc.nextLine());

        PaymentService ps;
        if(choice == 1){
            ps = new MoMoPaymentService();
        }
        else if(choice == 2){
            ps = new BankPaymentService();
        }
        else{
            System.out.println("Hình thức không hợp lệ");
            return;
        }

        ps.pay(orderId);

    }
}
