package com.SePractice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    void getmnthlyincome(){
    Employee employee = new Employee("Sare",18,8000);
    employee.getMonthlyIncome(5);
    System.out.println(employee.getSalary());
    }

    @Test
    void buy() {
    Employee employee = new Employee("Sare",18,8000);
    employee.buy(50);
    System.out.println(employee.getSalary());
    }

    @Test
    void testassertEquals() {
    Employee employee = new Employee("Sare",18,8000);
    assertEquals(employee.getSalary(),800);
    }

    @Test
    void testasserynotequal() {
    Employee employee = new Employee("Sare",18,8000);
    assertNotEquals(employee.getSalary(),8000);
    }

    @Test
    void testasserttrue() {
        Employee employee = new Employee("Sare",18,8000);
        assertTrue(employee.getSalary()>=8000);
    }

    @Test
    void testassertfalse() {
        Employee employee = new Employee("Sare",18,8000);
        assertFalse(employee.getSalary()>=8000);
    }
    @Test
    void assertnull() {
        Employee employee = new Employee("Sare",18,8000);
        assertNull(employee.getSalary());
    }
}