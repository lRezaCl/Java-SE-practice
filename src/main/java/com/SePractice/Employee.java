package com.SePractice;

public class Employee {
    private int id;
    private String name;
    private String lname;
    private double salary;

    public Employee(String name, String lname,double salary) {
        this.name = name;
        this.lname = lname;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getLname() {
        return lname;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lname='" + lname + '\'' +
                ", salary=" +
                '}';
    }

}
