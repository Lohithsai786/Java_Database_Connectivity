package com.studyopedia;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Scanner;
import javax.management.InvalidApplicationException;

public class MainClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        while (flag) {
            System.out.println("1. Read the data");
            System.out.println("2. Insert the data to the table");
            System.out.println("3. Update the data to the table");
            System.out.println("4. Delete the data from the table");
            System.out.println("5. Exiting...");

            int num = sc.nextInt();
            sc.nextLine(); 

            try {
                if (num <= 0 || num > 5) {
                    throw new InvalidApplicationException(
                            "The values should be in the range of 1-5 only..");
                }

                switch (num) {
                case 1:
                    System.out.println("Enter SELECT query:");
                    String query = sc.nextLine();
                    readQuery(query);
                    break;

                case 2:
                    System.out.println("Enter INSERT query:");
                    query = sc.nextLine();
                    insertUpdateDeleteQuery(query);
                    break;

                case 3:
                    System.out.println("Enter UPDATE query:");
                    query = sc.nextLine();
                    insertUpdateDeleteQuery(query);
                    break;

                case 4:
                    System.out.println("Enter DELETE query:");
                    query = sc.nextLine();
                    insertUpdateDeleteQuery(query);
                    break;

                case 5:
                    flag = false;
                    System.out.println("Exiting...");
                    break;
                }

            } catch (InvalidApplicationException | SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        sc.close();
    }

    public static void readQuery(String query) throws SQLException {
        PreparedStatement pt = ConnectionDemo.getConnection(query);
        ResultSet res = pt.executeQuery();
        ResultSetMetaData rsmd = res.getMetaData();

        while (res.next()) {
            for (int i = 1; i <= rsmd.getColumnCount(); i++) {
                System.out.print(res.getString(i) + " ");
            }
            System.out.println();
        }
    }

    public static void insertUpdateDeleteQuery(String query) throws SQLException {
        PreparedStatement pt = ConnectionDemo.getConnection(query);
        int val = pt.executeUpdate();
        System.out.println(val + " Rows affected...");
    }
}
