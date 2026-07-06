package week14and15;
import java.sql.*;

public class InsertData {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "password");

            Statement stmt = con.createStatement();

            String sql =
                    "INSERT INTO Student VALUES(1,'Bushra',100)";

            stmt.executeUpdate(sql);

            System.out.println("Data Inserted");

            stmt.close();
            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}