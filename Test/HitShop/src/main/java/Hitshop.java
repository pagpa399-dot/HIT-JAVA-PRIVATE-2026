import controller.OrderController;
import controller.ProductController;
import controller.PaymentController;
import dto.CustomerDTO;
import dto.ProductDTO;
import dto.OrderDTO;
import java.util.Scanner;

public class Hitshop {

    public static final Scanner sc = new Scanner(System.in);
    public static OrderController orderController = new OrderController();
    public static ProductController productController = new ProductController();
    public static PaymentController paymentController = new PaymentController();

//    public static ProductService pService = new ProductServiceImpl();
//    public static OrderService oService = new OrderServiceImpl(sc);
//
//    public static CustomerDaoImpl customerDao = new CustomerDaoImpl();
//    public static ProductDaoImpl productDao = new ProductDaoImpl();
//
//    private static OrderFileStore fileStore = new OrderFileStore();

    public static void main(String[] args) {

//        pService.addProduct(new model.GeneralProduct("P01", "Áo thun", 150000, 20));
//        pService.addProduct(new model.GeneralProduct("P02", "Bình nước", 50000, 10));

//        try {
//            if (productDao.findById("P01") == null) {
//                pService.addProduct(
//                        new GeneralProduct("P01", "Áo thun", 150000, 20)
//                );
//            }
//
//            if (productDao.findById("P02") == null) {
//                pService.addProduct(
//                        new GeneralProduct("P02", "Bình nước", 50000, 10)
//                );
//            }
//        } catch (SQLException e) {
//            System.out.println("Loi ket noi: " + e.getMessage());
//            return;
//        }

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

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addOrder();
                        break;
                    case 2:
                        System.out.println(orderController.getOrderList());
                        break;
                    case 3:
                        updateOrder();
                        break;
                    case 4:
                        deleteOrder();
                        break;
                    case 5:
                        checkProduct();
                        break;
                    case 6:
                        payOrder();
                        break;
                    case 7:
                        System.out.println(orderController.saveOrders());
                        break;
                    case 8:
                        System.out.println(orderController.readOrders());
                        break;
                    case 0:
                        System.out.println("Thoát");
                        return;
                    default:
                        System.out.println("Chức năng không hợp lệ");
                }
            }catch (NumberFormatException e) {
                System.out.println("Lua chon phai la so nguyen");
                continue;
            }catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    private static void addOrder() {

        System.out.print("Nhập mã đơn hàng: ");
        String orderId = sc.nextLine();


        CustomerDTO customerDTO = inputCustomerDTO();
        ProductDTO productDTO = inputProductDTO();

        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());

        OrderDTO orderDTO = new OrderDTO(orderId, customerDTO, productDTO, quantity);

        System.out.println(orderController.addOrder(orderDTO));
//        System.out.println("=== Nhập thông tin khách hàng ===");
//        System.out.print("Nhập mã khách hàng: ");
//        String customerId = sc.nextLine();
//        System.out.print("Nhập tên khách hàng: ");
//        String customerName = sc.nextLine();
//        System.out.print("Nhập số điện thoại: ");
//        String customerPhone = sc.nextLine();
//
//        System.out.println("=== Chọn loại sản phẩm ===");
//        System.out.println("1. model.Product - Sản phẩm thông thường");
//        System.out.println("2. model.Book - Sách");
//        System.out.println("3. model.Cake - Bánh");
//        System.out.print("Lựa chọn của bạn: ");
//        int select = Integer.parseInt(sc.nextLine());
//
//        Product product = null;
//
//        System.out.print("Nhập mã sản phẩm: ");
//        String productId = sc.nextLine();
//        System.out.print("Nhập tên sản phẩm: ");
//        String productName = sc.nextLine();
//        System.out.print("Nhập giá sản phẩm: ");
//        double productPrice = Double.parseDouble(sc.nextLine());
//        System.out.print("Nhập tồn kho: ");
//        int productStock = Integer.parseInt(sc.nextLine());
//
//        switch(select){
//            case 1:
//                product = new GeneralProduct(productId, productName, productPrice, productStock);
//                break;
//            case 2:
//                System.out.println("Nhập tên tác giả: ");
//                String author = sc.nextLine();
//                product = new Book(productId, productName, productPrice, productStock, author);
//                break;
//            case 3:
//                System.out.println("Nhập thương hiệu bánh: ");
//                String brand = sc.nextLine();
//                product = new Cake(productId, productName, productPrice, productStock, brand);
//                break;
//            default:
//                throw new IllegalArgumentException("San pham khong hop le");
//        }
//
//        Product oldProduct = productDao.findById(productId);
//
//        if (oldProduct == null) {
//            pService.addProduct(product);
//        } else {
//            product = oldProduct;
//        }
//
//        Customer oldCustomer = customerDao.findById(customerId);
//
//        Customer customer;
//
//        if (oldCustomer == null) {
//            customer = new Customer(customerId, customerName, customerPhone);
//            customerDao.addCustomer(customer);
//        } else {
//            customer = oldCustomer;
//        }
//
//        System.out.print("Nhập số lượng mua: ");
//        int quantity = Integer.parseInt(sc.nextLine());
//
//        Order order = new Order(orderId, customer, product, quantity);
//
//        oService.addOrder(order);

    }

    private static CustomerDTO inputCustomerDTO() {

        System.out.print("Nhập mã khách hàng: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên khách hàng: ");
        String name = sc.nextLine();

        System.out.print("Nhập số điện thoại: ");
        String phone = sc.nextLine();

        return new CustomerDTO(id, name, phone);
    }

    private static ProductDTO inputProductDTO() {

        System.out.println("1. Sản phẩm thường");
        System.out.println("2. Sách");
        System.out.println("3. Bánh");
        System.out.print("Chọn loại sản phẩm: ");

        int choice = Integer.parseInt(sc.nextLine());

        String type;
        String author = null;
        String brand = null;

        switch (choice) {

            case 1:
                type = "GENERAL";
                break;

            case 2:
                type = "BOOK";

                System.out.print("Nhập tên tác giả: ");
                author = sc.nextLine();
                break;

            case 3:
                type = "CAKE";

                System.out.print("Nhập thương hiệu: ");
                brand = sc.nextLine();
                break;

            default:
                throw new IllegalArgumentException(
                        "Loại sản phẩm không hợp lệ!"
                );
        }

        System.out.print("Nhập mã sản phẩm: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng tồn kho: ");
        int stock = Integer.parseInt(sc.nextLine());

        return new ProductDTO(type, id, name, price, stock, author, brand);
    }


//    private static void printOrders() {
//        try {
//            oService.printOrders();
//        } catch (SQLException e) {
//            System.out.println("Lỗi: " + e.getMessage());
//        }
//    }

//        if (orders.isEmpty()) {
//            System.out.println("Danh sách đơn hàng trống!");
//            return;
//        }
//
//        for (model.Order order : orders) {
//            System.out.println(order.toString());
//        }
//    }

    private static void deleteOrder() {
        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String orderId = sc.nextLine();

        System.out.println(orderController.deleteOrder(orderId));
    }

    private static void updateOrder()  {
        System.out.print("Nhập mã đơn hàng cần sửa: ");
        String orderId = sc.nextLine();

        System.out.println("1. Sửa mã đơn hàng");
        System.out.println("2. Sửa thông tin khách hàng");
        System.out.println("3. Sửa thông tin sản phẩm");
        System.out.println("4. Sửa số lượng");
        System.out.print("Chọn thông tin cần sửa: ");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {

            case 1:
                System.out.print("Nhập mã đơn hàng mới: ");
                String newId = sc.nextLine();

                System.out.println(
                        orderController.updateOrderId(orderId, newId)
                );
                break;

            case 2:
                CustomerDTO customerDTO = inputCustomerDTO();

                System.out.println(
                        orderController.updateOrderCustomer(
                                orderId,
                                customerDTO
                        )
                );
                break;

            case 3:
                ProductDTO productDTO = inputProductDTO();

                System.out.println(
                        orderController.updateOrderProduct(
                                orderId,
                                productDTO
                        )
                );
                break;

            case 4:
                System.out.print("Nhập số lượng mới: ");
                int quantity = Integer.parseInt(sc.nextLine());

                System.out.println(
                        orderController.updateOrderQuantity(
                                orderId,
                                quantity
                        )
                );
                break;

            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

//        model.Order orderUpdate = null;
//
//        for (model.Order order : orders) {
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
//        System.out.println("2. Sửa model.Customer");
//        System.out.println("3. Sửa model.Product");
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
//                model.Customer customer = new model.Customer(customerId, customerName, customerPhone);
//
//                orderUpdate.setCustomer(customer);
//                break;
//
//            case 3:
//                System.out.println("=== Chọn loại sản phẩm mới ===");
//                System.out.println("1. model.Product - Sản phẩm thông thường");
//                System.out.println("2. model.Book - Sách");
//                System.out.println("3. model.Cake - Bánh");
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
//                model.Product newProduct;
//                switch (select) {
//                    case 1:
//                        newProduct = new model.Product(productId, productName, productPrice, productStock);
//                        break;
//                    case 2:
//                        System.out.print("Nhập tên tác giả: ");
//                        String author = sc.nextLine();
//                        newProduct = new model.Book(productId, productName, productPrice, productStock, author);
//                        break;
//                    case 3:
//                        System.out.print("Nhập thương hiệu bánh: ");
//                        String brand = sc.nextLine();
//                        newProduct = new model.Cake(productId, productName, productPrice, productStock, brand);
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

    private static void checkProduct() {
        System.out.println("Nhập mã sản phẩm cần kiểm tra: ");
        String id = sc.nextLine();

        System.out.println(productController.checkExpensive(id));
    }

    private static void payOrder() {
        System.out.println("Nhập mã cần thanh toán: ");
        String orderId = sc.nextLine();

        System.out.println("1. Thanh toán qua MoMo");
        System.out.println("2. Thanh toán qua HITBank");
        System.out.print("Chọn phương thức thanh toán: ");

        int method = Integer.parseInt(sc.nextLine());

        System.out.println(paymentController.pay(orderId, method));

//        System.out.println("--Chọn hình thức");
//        System.out.println("1. MoMo");
//        System.out.println("2. HITBank");
//        System.out.println("Lựa chọn của bạn: ");
//        int choice = Integer.parseInt(sc.nextLine());
//
//        PaymentService ps;
//        if(choice == 1){
//            ps = new MoMoPaymentService();
//        }
//        else if(choice == 2){
//            ps = new BankPaymentService();
//        }
//        else{
//            System.out.println("Hình thức không hợp lệ");
//            return;
//        }
//
//        ps.pay(orderId);

    }
}
