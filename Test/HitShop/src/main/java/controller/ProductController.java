package controller;

import model.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;
import java.sql.SQLException;

public class ProductController {
    private ProductService productService;

    public ProductController() {
        productService = new ProductServiceImpl();
    }

    public String checkExpensive(String productId) {
        try {
            Product product = productService.findById(productId);

            if (product == null) {
                return "Khong tim thay sp";
            }

            if (product.getPrice() > 1000000) {
                return "Dat";
            } else {
                return "Khong dat";
            }
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Loi: " + e.getMessage();
        }
    }
}
