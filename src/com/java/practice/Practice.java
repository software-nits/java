package com.java.practice;

import com.java.practice.comparator.MyComparator;
//import javafx.util.Pair;

import java.text.MessageFormat;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Comparator.*;
import static java.util.stream.Collectors.*;

public class Practice {

    static void main() {
        MessageFormat msgFmt = new MessageFormat("The disk \"{0}\" contains {1,choice,0#no files|1#one file|1< {1,number,integer} files}.");
        Object[] args = {"MyDisk", 0, 4};
        String result = msgFmt.format(args);
        System.out.println(result);
        System.out.println(UUID.randomUUID().toString());

        List<String> name = Arrays.asList("rajnish", "kunal", "manish", "ravi");
        name.stream().filter(nam -> nam.contains("ish")).forEach(getPrintln());
        name.stream().sorted(comparing(s -> s)).forEach(System.out::println);
        System.out.println("sort using reverseOrder.");
        name.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        name.stream().sorted().forEach(System.out::println);
        List<Employee> employees = Employee.getEmployees();
        employees.stream().filter(employee -> employee.getId() < 109).forEach(System.out::println);
        System.out.println("sort using my comparator.");
        employees.stream().sorted(new MyComparator()).forEach(System.out::println);
        employees.stream().sorted((employee1, employee2) ->
                employee1.getId().compareTo(employee2.getId()) == 0 ? employee1.getName().compareTo(employee2.getName()) : employee1.getId().compareTo(employee2.getId())
        ).forEach(System.out::println);
        System.out.println("sort with 2 fields.----------------------------------------------------------------------------------------");
        employees.stream().sorted(Comparator.comparingInt(Employee::getId).thenComparing(Employee::getName)).forEach(System.out::println);
        Employee optionalEmployee = employees.stream().filter(employee -> employee.getId() > 109).findAny().orElse(new Employee("default", 100, "india"));
        System.out.println("employee " + optionalEmployee);
        System.out.println("sort using Comparator.comparing method.");
        employees.stream().sorted(comparing(Employee::getId)).forEach(System.out::println);
        System.out.println("sort using lambda comparator object.");
        employees.stream().sorted((employee1, employee2) -> -employee1.getId().compareTo(employee2.getId())).forEach(System.out::println);
        employees.stream().map(Employee::getAddress).toList().forEach(System.out::println);
        String listToString = employees.stream().map(Employee::getName).collect(joining(", ", "[", "]"));

        List<String> list = Arrays.asList("abc1", "abc2", "abc3");
        long size = list.stream().map(element -> element.substring(0, 3)).count();
        System.out.println("size: " + size + " " + listToString);

        List<String> list1 = Arrays.asList("cde1", "cde2", "cde3");
        List<String> list2 = Arrays.asList("efg1", "efg2", "efg3");
        List<List<String>> listOfList = Arrays.asList(list, list1, list2);
        System.out.println(listOfList.stream().map(liste -> liste.stream().map(String::toString).collect(joining(",", "[", "]"))).collect(Collectors.toList()));
        System.out.println(listOfList.stream().flatMap(lists -> lists.stream().map(String::toString)).collect(Collectors.joining(",", "[", "]")));

        System.out.println("grouping wise example----------");
//        employees.stream().collect(groupingBy(emp->emp.getName())).entrySet().forEach(System.out::println);
        employees.stream().collect(groupingBy(Employee::getName)).entrySet().forEach(System.out::println);
        employees.stream().collect(groupingBy(Employee::getName, averagingInt(Employee::getId))).entrySet().forEach(System.out::println);
        System.out.println("sum-----------------------------------------.");
        employees.stream().collect(groupingBy(Employee::getName, summingInt(Employee::getId))).entrySet().forEach(System.out::println);
        employees.stream().collect(groupingBy(Employee::getName, summarizingInt(Employee::getId))).entrySet().forEach(System.out::println);
        employees.stream().collect(groupingBy(Employee::getName, LinkedHashMap::new, counting())).entrySet().forEach(System.out::println);
        employees.stream().collect(groupingBy(Employee::getName, counting())).entrySet().forEach(System.out::println);
        Map<String, Long> map = employees.stream().collect(groupingBy(Employee::getName, counting()));
        LinkedHashMap<String, Long> collect1 = map.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(toMap(Map.Entry::getKey, Map.Entry::getValue, (existing, ignored) -> existing, LinkedHashMap::new));
        TreeMap<String, Long> collect2 = map.entrySet().stream().collect(toMap(Map.Entry::getKey, Map.Entry::getValue, (existing, ignored) -> existing, TreeMap::new));
//        employees.stream().collect(groupingBy(Employee::getName, mapping(employee -> new Pair<>(employee.getAddress(),employee.getId()), toList()))).entrySet().forEach(System.out::println);
//        employees.stream().collect(groupingBy(employee -> new Pair<>(employee.getName(),employee.getId()), mapping(Employee::getId, toList()))).entrySet().forEach(System.out::println);
//        employees.stream().collect(groupingBy(employee -> new Pair<>(employee.getName(),employee.getId()), counting())).entrySet().forEach(System.out::println);
        List<Integer> numbers = Arrays.asList(7, 9, 6, 12, 21, 8, 8, 9);

        //find duplicates elements
        //numbers.stream().collect(groupingBy()).
        // cts
        //duplicate
        numbers.stream().collect(groupingBy(integer -> integer, counting())).entrySet().stream().filter(entry -> entry.getValue() > 1).forEach(System.out::println);
        //remove duplicate
        numbers.stream().distinct().toList().forEach(System.out::print);
        List<Integer> collect = numbers.stream().filter(num -> num % 2 == 0).toList();
        System.out.println();
        numbers.stream().collect(groupingBy(integer -> integer)).entrySet().forEach(System.out::println);
        Optional<Integer> optionalSecondMax = numbers.stream().sorted(comparing(integer -> (Integer) integer).reversed()).skip(1).findFirst();
        Optional<Integer> optionalMax = numbers.stream().max(comparing(Integer::intValue));
        Optional<Integer> optionalMin = numbers.stream().min(comparing(Integer::intValue));
        Integer sum = numbers.stream().reduce(0, Integer::sum);
        Integer sum1 = numbers.stream().reduce(0, (integer, integer2) -> integer + integer2);
        OptionalDouble average = numbers.stream().mapToDouble(integer -> integer).average();
        groupAnagrams();
        System.out.println(MessageFormat.format("max num is: {0} second max: {1} minimum is: {2}", optionalMax.orElse(0), optionalSecondMax.orElse(0), optionalMin.orElse(-1)));
        System.out.printf("average %s sum: %d%n", average.orElse(0.00), sum);
        System.out.println(firstNonRepeatingCharacter());
        String l = "This is my tree".chars().mapToObj(ch -> (char) ch).collect(groupingBy(Function.identity(), LinkedHashMap::new, counting())).entrySet().stream().filter(entry -> entry.getValue() == 1).map(entry -> entry.getKey().toString()).collect(joining(","));
        System.out.println(l);
        nthNonRepeatingCharacter();
    }

    private static Consumer<String> getPrintln() {
        return System.out::println;
    }

    private static void groupAnagrams() {
        List<String> list = Arrays.asList("pool", "loop", "stream", "arc", "odor", "car", "rood", "meats", "fires", "fries", "night", "thing", "mates", "teams");
        Map<String, List<String>> collect = list.stream().collect(groupingBy(Practice::sortChars));
        System.out.println(collect);
        //group anagrams using java 8 stream
        list.stream().collect(Collectors.groupingBy(s -> {
            char[] chars = new char[26];
            for (char c : s.toCharArray()) chars[c-'a']++;
            return new String(chars);
        })).values().forEach(System.out::println);
    }

    public static String sortChars(String input) {
        char[] characters = input.toCharArray();
        Arrays.sort(characters);
        return new String(characters);
    }

    private static void nthNonRepeatingCharacter() {

        int n = 3;
        char l = "This is my throne".chars().mapToObj(i -> (char) i).collect(groupingBy(Character::toLowerCase, LinkedHashMap::new, counting()))
                .entrySet().stream().filter(entry -> entry.getValue() == 1L).limit(n).map(Map.Entry::getKey).toList().reversed().getFirst();

        List<Map.Entry<Character, Long>> map = "This is my throne".chars().mapToObj(i -> (char) i).collect(groupingBy(Character::toLowerCase, counting()))
                .entrySet().stream().sorted(comparingLong(Map.Entry::getValue)).toList();
        System.out.println(n + "th non repeating character is:" + map);
        System.out.println(n + "th non repeating character is:" + l);
    }

    private static Character firstNonRepeatingCharacter() {
        String l = "This is my throne".chars()           // IntStream
                .mapToObj(i -> (char) i)  // convert to lowercase Character.toLowerCase((char) i) & then to Character object Stream
                .collect(groupingBy(Character::toLowerCase, LinkedHashMap::new, counting())) // store in a LinkedHashMap with the count
                .entrySet().stream()                       // EntrySet stream
                .filter(entry -> entry.getValue() == 1L)   // extracts characters with a count of 1
                .map(characterLongEntry -> characterLongEntry.getKey().toString()).collect(joining(","));

        System.out.println(l);
        return "This is my home".chars()           // IntStream
                .mapToObj(i -> (char) i)  // convert to lowercase Character.toLowerCase((char) i) & then to Character object Stream
                .collect(Collectors.groupingBy(Function.identity(), () -> new LinkedHashMap<>(), Collectors.counting())) // store in a LinkedHashMap with the count
                .entrySet().stream()                       // EntrySet stream
                .filter(entry -> entry.getValue() > 1L)   // extracts characters with a count of 1
                .map(Map.Entry::getKey)              // get the keys of EntrySet
                .findFirst().orElse(' ');
    }

}
