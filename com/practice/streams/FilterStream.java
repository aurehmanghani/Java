package com.practice.streams;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FilterStream {
    public static void main(String[] args) {
        
        Employee emp = new Employee();
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(101,"Ali","IT",5000,LocalDate.of(2024, 1, 15), "john@company.com",30,"Developer"));
        empList.add(new Employee(101,"abil","IT",2900,LocalDate.of(2024, 1, 15), "john@company.com",30,"Developer"));
        empList.add(new Employee(101,"aamir","IT",7000,LocalDate.of(2024, 1, 15), "john@company.com",30,"Developer"));
        empList.add(new Employee(101,"asif","IT",15000,LocalDate.of(2024, 1, 15), "john@company.com",30,"Developer"));
        empList.add(new Employee(101,"nasir","IT",10222,LocalDate.of(2024, 1, 15), "john@company.com",30,"Developer"));
        empList.add(new Employee(101,"nabel","IT",33332,LocalDate.of(2024, 1, 15), "john@company.com",30,"Developer"));
        
        empList.forEach((em) ->{
            System.out.println(em.getName());
        });
        
    }
}
