package service.impl;

import dao.OrderDAO;
import dao.CustomerDAO;
import dao.ProductDAO;
import dao.OrderFileStore;

import dao.impl.OrderdaoImpl;
import dao.impl.CustomerDaoImpl;
import dao.impl.ProductDaoImpl;

import dto.OrderDTO;
import dto.CustomerDTO;
import dto.ProductDTO;

import model.Order;
import model.Customer;
import model.Product;
import model.GeneralProduct;
import model.Book;
import model.Cake;

import service.OrderService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {

//    private OrderdaoImpl orderDAO = new OrderdaoImpl();
//    private Scanner sc;
//
//    public OrderServiceImpl(Scanner sc) {
//        this.sc = sc;
//    }

    private OrderDAO orderDAO = new OrderdaoImpl();
    private CustomerDAO customerDAO = new CustomerDaoImpl();
    private ProductDAO productDAO = new ProductDaoImpl();
    private OrderFileStore fileStore = new OrderFileStore();

    @Override
    public void addOrder(OrderDTO orderDTO) throws SQLException {
        if (orderDTO == null) {
            throw new IllegalArgumentException("Don hang khong duoc rong!");
        }

        if (orderDTO.getId() == null || orderDTO.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Ma don hang khong hop le!");
        }

        if (orderDAO.findById(orderDTO.getId()) != null) {
            throw new IllegalArgumentException("Ma don hang da ton tai!");
        }

        CustomerDTO customerDTO = orderDTO.getCustomer();

        if (customerDTO == null || customerDTO.getId() == null || customerDTO.getId().isBlank()) {
            throw new IllegalArgumentException("Thong tin khach hang khong hop le!");
        }

        Customer customer = customerDAO.findById(customerDTO.getId());

        boolean newCustomer = false;

        if (customer == null) {
            validateCustomerDTO(customerDTO);

            customer = new Customer(customerDTO.getId(), customerDTO.getName(), customerDTO.getPhone()
            );

            newCustomer = true;
        }

        ProductDTO productDTO = orderDTO.getProduct();

        if (productDTO == null || productDTO.getId() == null || productDTO.getId().isBlank()) {
            throw new IllegalArgumentException("Thong tin sp khong hop le");
        }

        Product product = productDAO.findById(productDTO.getId());

        boolean newProduct = false;

        if (product == null) {
            validateProductDTO(productDTO);

            product = createProduct(productDTO);

            newProduct = true;
        }

        int quantity = orderDTO.getQuantity();

        if (quantity <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }

        if (quantity > product.getStock()) {
            throw new IllegalArgumentException("Khong du hang trong kho!");
        }

        Order order = new Order(orderDTO.getId(), customer, product, quantity);

        if (newCustomer) {
            customerDAO.addCustomer(customer);
        }

        if (newProduct) {
            productDAO.addProduct(product);
        }

//        if (orderDAO.findById(order.getId()) != null) {
//            throw new IllegalArgumentException("Ma don hang da ton tai!");
//        }

        orderDAO.addOrder(order);

//        System.out.println("Them don hang thanh cong!");
    }

//    @Override
//    public void printOrders() throws SQLException {
//        List<Order> orders = orderDAO.findAll();
//
//        if (orders.isEmpty()) {
//            System.out.println("Danh sach don hang rong!");
//            return;
//        }
//
//        for (Order order : orders) {
//            System.out.println(order);
//        }
//    }

    @Override
    public List<Order> getOrders() throws SQLException {
        return orderDAO.findAll();
    }

    @Override
    public void updateOrderId(String id, String newId) throws SQLException {

        Order oldOrder = findOrder(id);

        if (newId == null || newId.isBlank()) {
            throw new IllegalArgumentException("Ma don hang khong hop le");
        }

        if (!id.equals(newId) && orderDAO.findById(newId) != null){
            throw new IllegalArgumentException("Ma don hang moi da ton tai!");
        }

        Order newOrder = new Order( newId, oldOrder.getCustomer(), oldOrder.getProduct(), oldOrder.getQuantity());

        if (!orderDAO.updateOrder(id, newOrder)) {
            throw new IllegalArgumentException("Khong tim thay don hang!");
        }
    }

    @Override
    public void updateOrderCustomer(String id, CustomerDTO customerDTO) throws SQLException {

        Order oldOrder = findOrder(id);

        if (customerDTO == null || customerDTO.getId() == null || customerDTO.getId().isBlank()) {
            throw new IllegalArgumentException("Thong tin khach hang khong hop le!");
        }

        Customer customer = customerDAO.findById(customerDTO.getId());

        boolean newCustomer = false;

        if (customer == null) {
            validateCustomerDTO(customerDTO);

            customer = new Customer(customerDTO.getId(), customerDTO.getName(), customerDTO.getPhone()
            );

            newCustomer = true;
        }

        Order newOrder = new Order(oldOrder.getId(), customer, oldOrder.getProduct(), oldOrder.getQuantity()
        );

        if (newCustomer) {
            customerDAO.addCustomer(customer);
        }

        if (!orderDAO.updateOrder(id, newOrder)) {
            throw new IllegalArgumentException("Khong tim thay don hang!");
        }
    }

    @Override
    public void updateOrderProduct(String id, ProductDTO productDTO)
            throws SQLException {

        Order oldOrder = findOrder(id);

        if (productDTO == null || productDTO.getId() == null
                || productDTO.getId().isBlank()) {
            throw new IllegalArgumentException("Thong tin san pham khong hop le!");
        }

        Product product = productDAO.findById(productDTO.getId());

        boolean newProduct = false;

        if (product == null) {
            validateProductDTO(productDTO);

            product = createProduct(productDTO);

            newProduct = true;
        }

        // Kiểm tra số lượng cũ với tồn kho sản phẩm mới
        if (oldOrder.getQuantity() > product.getStock()) {
            throw new IllegalArgumentException(
                    "So luong don hang vuot qua ton kho san pham moi!"
            );
        }

        // Tạo đơn hàng mới
        Order newOrder = new Order(
                oldOrder.getId(),
                oldOrder.getCustomer(),
                product,
                oldOrder.getQuantity()
        );

        if (newProduct) {
            productDAO.addProduct(product);
        }

        if (!orderDAO.updateOrder(id, newOrder)) {
            throw new IllegalArgumentException("Khong tim thay don hang!");
        }
    }

    // 6. Đổi số lượng mua
    @Override
    public void updateOrderQuantity(String id, int quantity)
            throws SQLException {

        Order oldOrder = findOrder(id);

        if (quantity <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }

        if (quantity > oldOrder.getProduct().getStock()) {
            throw new IllegalArgumentException("Khong du hang trong kho!");
        }

        Order newOrder = new Order(oldOrder.getId(), oldOrder.getCustomer(), oldOrder.getProduct(), quantity);

        if (!orderDAO.updateOrder(id, newOrder)) {
            throw new IllegalArgumentException("Khong tim thay don hang!");
        }
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        findOrder(id);

        if (!orderDAO.deleteOrder(id)) {
            throw new IllegalArgumentException("Khong tim thay don hang");
        }

    }

    @Override
    public void saveOrdersToFile() throws SQLException, IOException {

        List<Order> orders = orderDAO.findAll();

        fileStore.saveOrders(orders);
    }

    @Override
    public List<String> readOrdersFromFile() throws IOException {

        return fileStore.readOrders();
    }

    private Order findOrder(String id) throws SQLException {

        Order order = orderDAO.findById(id);

        if (order == null) {
            throw new IllegalArgumentException("Khong tim thay don hang");
        }

        return order;
    }

    private void validateCustomerDTO(CustomerDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("Thong tin khach hang khong hop le");
        }

        if (dto.getId() == null || dto.getId().isBlank()) {
            throw new IllegalArgumentException("Ma khach hang khong hop le");
        }

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("Ten khach hang khong hop le");
        }

        if (dto.getPhone() == null || dto.getPhone().isBlank()) {
            throw new IllegalArgumentException("So dien thoai khong hop le");
        }
    }

    private void validateProductDTO(ProductDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("Thong tin san pham khong hop le");
        }

        if (dto.getType() == null || dto.getType().isBlank()) {
            throw new IllegalArgumentException("Loai san pham khong hop le");
        }

        if (dto.getId() == null || dto.getId().isBlank()) {
            throw new IllegalArgumentException("Ma san pham khong hop le");
        }

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("Ten san pham khong hop le");
        }

        if (!Double.isFinite(dto.getPrice()) || dto.getPrice() <= 0) {
            throw new IllegalArgumentException("Gia san pham phai lon hon 0");
        }

        if (dto.getStock() < 0) {
            throw new IllegalArgumentException("Ton kho khong duoc am");
        }

        String type = dto.getType().trim().toUpperCase();

        if (type.equals("BOOK")) {

            if (dto.getAuthor() == null || dto.getAuthor().isBlank()) {
                throw new IllegalArgumentException("Ten tac gia khong hop le");
            }

        } else if (type.equals("CAKE")) {

            if (dto.getBrand() == null || dto.getBrand().isBlank()) {
                throw new IllegalArgumentException("Thuong hieu khong hop le");
            }

        } else if (!type.equals("GENERAL")) {

            throw new IllegalArgumentException("Loai san pham khong hop le");
        }
    }

    private Product createProduct(ProductDTO dto) {

        String type = dto.getType().trim().toUpperCase();

        switch (type) {

            case "GENERAL":
                return new GeneralProduct(dto.getId(), dto.getName(), dto.getPrice(), dto.getStock());

            case "BOOK":
                return new Book(dto.getId(), dto.getName(), dto.getPrice(), dto.getStock(), dto.getAuthor()
                );

            case "CAKE":
                return new Cake(dto.getId(), dto.getName(), dto.getPrice(), dto.getStock(), dto.getBrand());

            default:
                throw new IllegalArgumentException("Loai san pham khong hop le");
        }
    }
}




