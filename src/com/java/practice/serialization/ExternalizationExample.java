package com.java.practice.serialization;

import java.io.*;

//when only few properties is required to serialize.
public class ExternalizationExample {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Animal animal = new Animal("rajnish","Hyderabad", 301);
        FileOutputStream fileOutputStream = new FileOutputStream("animal.text");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(animal);
        FileInputStream fileInputStream = new FileInputStream("animal.text");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Animal animal1 = (Animal) objectInputStream.readObject();
        System.out.println(animal1);
    }
}
