package service.impl;

import dao.impl.ProductDaoImpl;
import model.Product;
import service.ProductService;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private ProductDaoImpl productDAO = new ProductDaoImpl();

//    @Override
//    public void addProduct(Product product) throws SQLException {
//        if (product == null) {
//            throw new IllegalArgumentException("San pham khong duoc rong!");
//        }
//
//        if (productDAO.findById(product.getId()) != null) {
//            throw new IllegalArgumentException("Ma san pham da ton tai!");
//        }
//
//        productDAO.addProduct(product);
//
//        System.out.println("Them san pham thanh cong!");
//    }

    @Override
    public Product findById(String id) throws SQLException {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong hop le!");
        }

        Product product = productDAO.findById(id);

        if (product == null) {
            throw new IllegalArgumentException("Khong tim thay san pham!");
        }

        return product;
    }

//    @Override
//    public void printProducts() throws SQLException {
//        List<Product> products = productDAO.findAll();
//
//        if (products.isEmpty()) {
//            System.out.println("Danh sach san pham rong!");
//            return;
//        }
//
//        for (Product product : products) {
//            System.out.println(product);
//        }
//    }

    @Override
    public List<Product> getProducts() throws SQLException {
        return productDAO.findAll();
    }
}
