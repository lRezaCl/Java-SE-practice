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
        double sa = Double.parseDouble(salary);

        Employee employee =new Employee(fname,lname,sa);
        EmployeeImp employeeImp = new EmployeeImp();
        employeeImp.saveEmployee(employee);

    }
}