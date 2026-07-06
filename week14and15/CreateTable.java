package week14and15;
import java.sql.*;

public class CreateTable {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "password");

            Statement stmt = con.createStatement();

            String sql =
                    "CREATE TABLE Student(" +
                            "ID INT, " +
                            "NAME VARCHAR(30), " +
                            "MARKS INT)";

            stmt.executeUpdate(sql);

            System.out.println("Table Created");

            stmt.close();
            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}