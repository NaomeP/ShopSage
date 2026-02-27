package ShopSage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ShopSage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Brand Name: ");
        String brand = sc.nextLine();

        Connection con = DBConnection.getConnection();

        try {

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM products_new WHERE Brand = ? ORDER BY `Selling Price` ASC LIMIT 1"
            );

            ps.setString(1, brand);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String model = rs.getString("Model");
                int selling = rs.getInt(7);
                int original = rs.getInt(8);

                System.out.println("\nBest Product Found:");
                System.out.println("Model: " + model);
                System.out.println("Best Price: ₹" + selling);
                System.out.println("You Save: ₹" + (original - selling));

            } else {

                System.out.println("No product found for this brand.");

            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}