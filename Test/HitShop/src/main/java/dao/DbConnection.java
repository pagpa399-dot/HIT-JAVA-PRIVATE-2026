package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class DbConnection {

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (InputStream input = DbConnection.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new SQLException("Khong tim thay application.properties");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new SQLException("Khong doc duoc file cau hinh", e);
        }

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }
}
