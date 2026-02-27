package ShopSage;
import java.sql.Connection;

import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {
            String url = "jdbc:mysql://localhost:3306/shopsage";
            String user = "root";
            String password = "Naome123#";

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully!");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}