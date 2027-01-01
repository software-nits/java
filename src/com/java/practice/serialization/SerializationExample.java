package com.java.practice.serialization;

import java.io.*;

public class SerializationExample {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Company company = new Company("capgemini",201,"Hyd");
        Employee employee = new Employee("rajnish",101,"Bihar", company);
        FileOutputStream fileOutputStream = new FileOutputStream("employee.text");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(employee);

        FileInputStream fileInputStream = new FileInputStream("employee.text");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Employee employee1 = (Employee) objectInputStream.readObject();
        System.out.println(employee1);

//        Dog dog = new Dog("dog");
//        objectOutputStream.writeObject(dog);
//        com.java.practice.externalization.Dog dogEx = (com.java.practice.externalization.Dog) objectInputStream.readObject();
//        System.out.println(dogEx);

    }
}
