package week14and15;

import java.sql.*;

public class SelectData {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "password");

            Statement stmt = con.createStatement();

            ResultSet rs =
                    stmt.executeQuery("SELECT * FROM Student");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("ID") + " " +
                                rs.getString("NAME") + " " +
                                rs.getInt("MARKS"));
            }

            stmt.close();
            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}