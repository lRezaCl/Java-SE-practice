package com.SePractice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class EmployeeImp implements EmployeeDAO{

    @Override
    public List<Employee> getAllEmployees() {
        return List.of();
    }

    @Override
    public Employee getEmployee(int id) {
        return null;
    }

    @Override
    public void saveEmployee(Employee employee) {
        Connection connection = DBManeger.getManeger().getConnection();
        String query = "INSERT INTO employee (fname,lname) VALUES(?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getLname());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

