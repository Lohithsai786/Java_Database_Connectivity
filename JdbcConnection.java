package com.studyopedia;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnectionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/abhi";
        String username = "root";
        String password = "Lohithsai@123";
        try {
        Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established successfully!");
            String query = "SELECT * FROM dept;";
            Statement st = con.createStatement();
            ResultSet res = st.executeQuery(query);
            while (res.next()) {
                System.out.println(
                        res.getString(1) + " " +
                        res.getString(2) + " " +
                        res.getString(3)
                );
            }
            res.close();
            st.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
