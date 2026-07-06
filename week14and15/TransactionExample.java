package week14and15;

import java.sql.*;

public class TransactionExample {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "password");

            con.setAutoCommit(false);

            Statement stmt = con.createStatement();

            stmt.executeUpdate(
                    "INSERT INTO Student VALUES(2,'Ali',90)");

            stmt.executeUpdate(
                    "INSERT INTO Student VALUES(3,'Sara',95)");

            con.commit();

            System.out.println("Transaction Completed");

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}