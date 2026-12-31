package dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbConnection {

    public static Connection getConnection() throws SQLException {

        Properties properties = new Properties();

        try (InputStream input = DbConnection.class.getClassLoader().getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new IllegalArgumentException("Không tìm thấy file");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalArgumentException("Không đọc được file");
        }

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }
}
