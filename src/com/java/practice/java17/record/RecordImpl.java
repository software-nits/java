package com.java.practice.java17.record;

public class RecordImpl {
    public static void main(String[] args) {
        EmployeeRecordData employeeRecordData = new EmployeeRecordData("rajnish", 35);
        EmployeeRecordData employeeRecordData1 = new EmployeeRecordData("rajnish", 35);
        System.out.println(employeeRecordData);
        System.out.println(employeeRecordData.age());
        System.out.println(employeeRecordData.name());
        System.out.println(employeeRecordData1.equals(employeeRecordData));
    }
}
