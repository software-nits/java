package com.java.practice.comparator;

import com.java.practice.Employee;

import java.util.Comparator;

public class MyComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee employee1, Employee employee2) {
        int result = employee1.getId().compareTo(employee2.getId());
        if(result==0) return employee1.getName().compareTo(employee2.getName());
        return result;
    }
}
