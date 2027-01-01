package com.java.practice;

import java.util.Map;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * TimeMap is a time-based key-value store that can store multiple values
 * for the same key at different integer timestamps and retrieve the value
 * associated with the largest timestamp_prev such that timestamp_prev <= timestamp.

 * Usage example:
 * TimeMap tm = new TimeMap();
 * tm.set("foo", "bar", 1);
 * String v = tm.get("foo", 3); // returns "bar"

 * Implementation notes:
 * - Internally maintains a Map<String, NavigableMap<Integer,String>> where
 *   each key maps to a TreeMap of timestamp -> value. TreeMap keeps timestamps
 *   sorted and supports floorEntry for an O(log n) lookup of the desired timestamp.
 * - set runs in O(log n) time for a key with n timestamps (TreeMap insertion).
 * - get runs in O(log n) time (floorEntry lookup).
 * - If no entry exists for a key or no timestamp_prev <= timestamp exists, get returns an empty String "".

 * Thread-safety: This implementation is NOT thread-safe. If concurrent access is required,
 * consider wrapping the internal map with synchronization or using concurrent collections.
 */
public class TimeMap {

    // Map from key -> (sorted map of timestamp -> value)
    private static final Map<String, NavigableMap<Integer, String>> store = new HashMap<>();

    static void main() {
        // set("foo","bar1" ,8 );
        // get("foo", 3) - ""
        // get("foo", 9) - bar1
        // get("foo", 8) - bar1
        //
        // set("foo","bar2" ,5 )
        // get("foo", 3) - ""
        // get("foo", 9) - bar1
        // get("foo", 6) - bar2
        //
        // set("foo","bar3" ,3 )
        // get("foo", 1) - ""
        // get("foo", 9) - bar1
        // get("foo", 4) - bar3
        //
        // set("foo","bar6" ,6 )
        // get("foo", 7) - bar6
        // get("foo", 2) - ""
        // get("foo", 4) - bar3
        //
        // set("foo2","bar6" ,6 )
        //
        // get("foo2", 7) - bar6
        // get("foo2", 2) - ""
        set("foo","bar1" ,8 );
        System.out.println(get("foo", 3));
        System.out.println(get("foo", 9));
        System.out.println(get("foo", 8));
        set("foo","bar2" ,5 );
        System.out.println(get("foo", 3));
        System.out.println(get("foo", 9));
        System.out.println(get("foo", 6));
        set("foo","bar3" ,3 );
        System.out.println(get("foo", 1));
        System.out.println(get("foo", 9));
        System.out.println(get("foo", 4));
        set("foo","bar6" ,6 );
        System.out.println(get("foo", 7));
        System.out.println(get("foo", 2));
        System.out.println(get("foo", 4));
        set("foo2","bar6" ,6 );
        System.out.println(get("foo2", 7));
        System.out.println(get("foo2", 2));
    }
    /**
     * Stores the key with the value at the given timestamp.
     * The timestamp does not need to be inserted in chronological order.
     * If the same key and timestamp are inserted multiple times, the latest
     * value will overwrite the previous one for that timestamp.
     *
     * @param key the key to store. Must be non-null.
     * @param value the value to associate with the key at the timestamp. Must be non-null.
     * @param timestamp an integer timestamp. Can be any int value; behavior is based on numeric ordering.
     * @throws NullPointerException if key or value is null.
     */
    public static void set(String key, String value, int timestamp) {
        if (key == null) throw new NullPointerException("key must not be null");
        if (value == null) throw new NullPointerException("value must not be null");
        store.computeIfAbsent(key, _ -> new TreeMap<>()).put(timestamp, value);
    }

    /**
     * Returns a value such that set was called previously with timestamp_prev <= timestamp.
     * If there are multiple such values, it returns the value associated with the largest timestamp_prev.
     * If there are no values, returns the empty string "".
     *
     * @param key the key to query.
     * @param timestamp the timestamp to query for.
     * @return the value with the greatest timestamp_prev <= timestamp, or "" if none exists.
     */
    public static String get(String key, int timestamp) {
        NavigableMap<Integer, String> tm = store.get(key);
        if (tm == null) return "Empty";
        Map.Entry<Integer, String> e = tm.floorEntry(timestamp);
        return (e == null) ? "Empty" : e.getValue();
    }
}
