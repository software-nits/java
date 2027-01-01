package com.java.practice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.Comparator.comparingDouble;
import static java.util.stream.Collectors.*;

public class StreamUse {
    static void main() {

        // coforge
        List<EmployeeData> employees = EmployeeData.getEmployees();
        // find second-highest salary employee
        employees.stream().sorted(Comparator.comparingDouble(EmployeeData::getSalary).reversed())
                .skip(1)
                .findFirst().ifPresent(employeeData -> System.out.println(employeeData.getName() + " : " + employeeData.getSalary()));
                //.toList().forEach(employeeData -> System.out.println(employeeData.getName() + " : " + employeeData.getSalary()));
        employees.stream().sorted(Comparator.comparingDouble(EmployeeData::getSalary).reversed())
                .collect(Collectors.toMap(EmployeeData::getSalary, Function.identity(), (first, second) -> first, TreeMap::new))
                .descendingMap()
                .values()
                .stream()
                .skip(1)
                .findFirst().ifPresent(employeeData -> System.out.println(employeeData.getName() + " : " + employeeData.getSalary()));
//                .skip(1).findFirst()
//                .ifPresent(employeeData -> System.out.println(employeeData.getName() + " : " + employeeData.getSalary()));
        // department wise employee names
        Map<String, List<String>> collect2 = employees.stream().collect(groupingBy(EmployeeData::getDepartment, mapping(EmployeeData::getName, toList())));
        System.out.println(collect2);
        // department wise highest salary employee
        employees.stream().collect(groupingBy(EmployeeData::getDepartment, maxBy(comparingDouble(EmployeeData::getSalary))))
                .forEach((key, value) -> System.out.println("Key: " + key + " value: " + value.orElse(new EmployeeData())));

        Map.Entry<String, Optional<EmployeeData>> departmentWiseHighestSalary = employees.stream()
                .collect(groupingBy(EmployeeData::getDepartment, maxBy(comparingDouble(EmployeeData::getSalary)))).entrySet()
                .stream().max(comparingDouble(e -> e.getValue().orElse(new EmployeeData()).getSalary())).orElse(null);
        assert departmentWiseHighestSalary != null;
        System.out.println(departmentWiseHighestSalary.getKey() +" : "+ departmentWiseHighestSalary.getValue());

        // company gspan
        String input = "Software Engineer";
//        output = {S=[0], o=[1], f=[2], t=[3], w=[4], a=[5], r=[6, 16], e=[7, 14, 15],  =[8], E=[9], n=[10, 13], g=[11], i=[12]}

        Map<Character, List<Integer>> charMap = IntStream.range(0, input.length()).boxed().collect(groupingBy(input::charAt));
        LinkedHashMap<Character, Long> charMap1 = IntStream.range(0, input.length()).boxed().collect(groupingBy(input::charAt, LinkedHashMap::new, counting()));

        System.out.println(charMap);
        System.out.println(charMap1);
        List<Student> students = getStudents();

        // find student with highest mark in any subject
        Optional<Subject> subject = students.stream().flatMap(student -> student.getSubjects().stream()).max(Comparator.comparingInt(Subject::getMark));
//        System.out.println(subject.isPresent()? subject.get().getMark(): 0 );
        System.out.println(subject.map(Subject::getMark).orElse(0));
        // find student with highest total marks
        Optional<Student> student3 = students.stream().max(Comparator.comparingInt(s -> s.getSubjects().stream().mapToInt(Subject::getMark).sum()));
        Student student1 = students.stream().sorted(Comparator.comparing(student -> student.getSubjects().stream().map(Subject::getMark).toList().stream().reduce(0, Integer::sum))).toList().get(students.size() - 1);
        String student2 = students.stream().max(Comparator.comparing(student -> student.getSubjects().stream().map(Subject::getMark).reduce(0, Integer::sum))).get().getName();

        System.out.println(student1.getName());
        System.out.println(student2);
        Map<String, List<List<Integer>>> collect = students.stream().collect(groupingBy(Student::getName, mapping(student -> student.getSubjects().stream().map(Subject::getMark).collect(toList()), toList())));
        Map<String, List<List<Integer>>> collect1 = students.stream().collect(groupingBy(Student::getName, mapping(student -> student.getSubjects().stream().map(Subject::getMark).collect(toList()), toList())));
//        Map<String, Integer> collect1 = students.stream().collect(groupingBy(Student::getName, mapping(student -> student.getSubjects().stream().map(Subject::getMark).reduce(0, Integer::sum), toList())))
//                .entrySet().stream().map(entry -> Map.entry(entry.getKey(), entry.getValue().getFirst())).collect(toMap(Map.Entry::getKey, Map.Entry::getValue));


//        students.stream().collect(groupingBy(Student::getName, Collectors.mapping(student5 -> student5.getSubjects().stream().reduce(0, (a,b)->a.getMark()+b.getMark())))


        Stream<Integer> stream1 = Stream.of(5, 10, 3, 12);
        Stream<Integer> stream2 = Stream.of(7, 9, 15, 4);
//        Optional<Integer> stream2Max = stream2.max(Comparator.comparingInt(Integer::intValue));
//        Optional<Integer> stream1Max = stream1.max(Comparator.naturalOrder());
        Optional<Integer> streamMax = Stream.concat(stream1, stream2).max(Comparator.comparingInt(Integer::intValue));
//        System.out.println(stream2Max.orElse(-1));
//        System.out.println(stream1Max.orElse(-1));
        System.out.println(streamMax.orElse(-1));
    }

    private static List<Student> getStudents() {
        return List.of(
                new Student("rajnish", List.of(new Subject("A", 1), new Subject("B", 89), new Subject("C", 52), new Subject("D", 92)))
                , new Student("manish", List.of(new Subject("A", 82), new Subject("B", 62), new Subject("C", 96), new Subject("D", 83)))
                , new Student("kunal", List.of(new Subject("A", 22), new Subject("B", 475), new Subject("C", 45), new Subject("D", 43)))
                , new Student("kunal23", List.of())
        );
    }
}

class EmployeeData{
    private int id;
    private String name="A";
    private String department="IT";
    private double salary=60000;

    public EmployeeData() {}
    public static List<EmployeeData> getEmployees() {
        return List.of(
                new EmployeeData(1, "A", "IT", 60000),
                new EmployeeData(1, "E", "IT", 50000),
                new EmployeeData(2, "B", "IT", 80000),
                new EmployeeData(3, "C", "HR", 50000),
                new EmployeeData(4, "D", "HR", 70000)
        );
    }

    public EmployeeData(int id, String name, String department, double salary) {
        this.id = id;
        this.salary = salary;
        this.department = department;
        this.name = name;
    }

    @Override
    public String toString() {
        return "EmployeeData{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}

class Student {
    String name;
    List<Subject> subjects;

    public String getName() {
        return name;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public Student(String name, List<Subject> subjects) {
        this.name = name;
        this.subjects = subjects;
    }
}

class Subject {
    String subjectName;
    int mark;

    public int getMark() {
        return mark;
    }

    public Subject(String subjectName, int mark) {
        this.subjectName = subjectName;
        this.mark = mark;
    }
}