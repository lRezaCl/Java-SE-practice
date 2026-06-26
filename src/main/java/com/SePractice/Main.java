package com.SePractice;

import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the fname");
//        String fname = sc.nextLine();
//        System.out.println("Enter the lname");
//        String lname = sc.nextLine();
//        System.out.println("Enter the salary");
//        String salary = sc.nextLine();
        try {
            Connection connection = DriverManager.getConnection("jdbc:h2:file:./test");
            Statement statement = connection.createStatement();

//            String query = String.format(
//                    "insert into EMPLOYEE (FNAME, LNAME, SALARY) values ( '%s', '%s', '%s') )"
//                    , fname, lname, salary);
//
//            statement.executeUpdate(query);
//            System.out.println("Employee inserted successfully");

            String querySelect = "select * from EMPLOYEE";
            ResultSet resultSet = statement.executeQuery(querySelect);
            while (resultSet.next()) {
                String string = resultSet.getString(1);
                String string1 = resultSet.getString(2);
                String string2 = resultSet.getString(3);
                String string3 = resultSet.getString(4);
                System.out.println(string + " " + string1 + " " + string2 + " " + string3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection Failed! Check output console");
        }
    }
}