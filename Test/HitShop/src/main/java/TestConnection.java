
import dao.DbConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Connection conn = DbConnection.getConnection();

            System.out.println("Ket noi MySQL thanh cong!");

            conn.close();

        } catch (SQLException e) {
            System.out.println("Ket noi that bai!");
            e.printStackTrace();
        }
    }
}

