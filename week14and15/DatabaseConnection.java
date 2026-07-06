package week14and15;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "password");

            System.out.println("Connected Successfully!");

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}