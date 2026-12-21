package dao.impl;

import dao.ProductDAO;
import dao.DbConnection;
import model.Book;
import model.Cake;
import model.GeneralProduct;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDAO{

    public void addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products(id, name, price, stock, type, author, brand) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, product.getId());
            ps.setString(2, product.getName());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());

            if (product instanceof Book) {
                Book book = (Book) product;

                ps.setString(5, "BOOK");
                ps.setString(6, book.getAuthor());
                ps.setNull(7, Types.VARCHAR);

            } else if (product instanceof Cake) {
                Cake cake = (Cake) product;

                ps.setString(5, "CAKE");
                ps.setNull(6, Types.VARCHAR);
                ps.setString(7, cake.getBrand());

            } else {
                ps.setString(5, "GENERAL");
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
            }

            ps.executeUpdate();
        }
    }

    public Product findById(String id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return createProduct(rs);
                }
            }
        }

        return null;
    }

    public List<Product> findAll() throws SQLException {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(createProduct(rs));
            }
        }

        return products;
    }

    private Product createProduct(ResultSet rs) throws SQLException {
        String id = rs.getString("id");
        String name = rs.getString("name");
        double price = rs.getDouble("price");
        int stock = rs.getInt("stock");
        String type = rs.getString("type");

        if ("BOOK".equals(type)) {
            return new Book(
                    id, name, price, stock,
                    rs.getString("author")
            );

        } else if ("CAKE".equals(type)) {
            return new Cake(
                    id, name, price, stock,
                    rs.getString("brand")
            );

        } else {
            return new GeneralProduct(
                    id, name, price, stock
            );
        }
    }
}

