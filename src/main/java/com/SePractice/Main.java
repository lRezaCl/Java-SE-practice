package com.SePractice;

import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the fname");
        String fname = sc.nextLine();
        System.out.println("Enter the lname");
        String lname = sc.nextLine();
        System.out.println("Enter the salary");
        String salary = sc.nextLine();
        try {
            Connection connection = DriverManager.getConnection("jdbc:h2:file:./test");
            String  query = "INSERT INTO employee (fname,lname,salary) VALUES (?,?,?)";

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, fname);
            preparedStatement.setString(2, lname);
            preparedStatement.setString(3, salary);

            preparedStatement.executeUpdate();

            System.out.println("Employee inserted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection Failed! Check output console");
        }
    }
}