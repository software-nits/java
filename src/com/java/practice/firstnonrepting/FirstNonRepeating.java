package com.java.practice.firstnonrepting;

import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FirstNonRepeating {
    static void main() {

        String s = "abcsdefafds";
        Hashtable<Character , Integer> hashtable = new Hashtable<>();
        for (char c : s.toCharArray()) {
            if(s.indexOf(c)==s.lastIndexOf(c)) {
                System.out.println(c);
                break;
            }
        }
        for (char c : s.toCharArray()) {
            hashtable.put(c ,  hashtable.getOrDefault(c , 0) +1);
        }
        if (!hashtable.containsValue(1)) System.out.println(-1);

        for (int i = 0; i < s.length(); i++) {
            if (hashtable.get(s.charAt(i)) == 1) System.out.println(i);
        }

        for (int i = 0; i < s.length(); i++) {
            if (hashtable.get(s.charAt(i)) > 1) System.out.println("first repeating char is "+s.charAt(i));
        }

        char cha = s.chars()           // IntStream
                .mapToObj(i -> (char) i)  // convert to lowercase Character.toLowerCase((char) i) & then to Character object Stream
                .collect(Collectors.groupingBy(c->c, LinkedHashMap::new, Collectors.counting())) // store in a LinkedHashMap with the count
                .entrySet().stream()                       // EntrySet stream
                .filter(entry -> entry.getValue() == 1L)   // extracts characters with a count of 1
                .map(Map.Entry::getKey)              // get the keys of EntrySet
                .findFirst().orElse(' ');

        System.out.println(cha);
    }

}
