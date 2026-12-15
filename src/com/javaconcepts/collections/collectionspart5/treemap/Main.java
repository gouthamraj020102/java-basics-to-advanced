package com.javaconcepts.collections.collectionspart5.treemap;

import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        Map<Integer, String> map1 = new TreeMap<>((Integer key1, Integer key2) -> key2 - key1);
        map1.put(21, "SJ");
        map1.put(11, "PJ");
        map1.put(13, "KJ");
        map1.put(5, "TJ");
        // decreasing order
        map1.forEach((Integer key, String value) -> System.out.println(key + " : " + value));

        System.out.println("---------------------");
        Map<Integer, String> map2 = new TreeMap<>();
        map2.put(21, "SJ");
        map2.put(11, "PJ");
        map2.put(13, "KJ");
        map2.put(5, "TJ");
        // increasing order
        map2.forEach((Integer key, String value) -> System.out.println(key + " : " + value));

        // Methods available in SortedMap interface
        System.out.println("---------------------");
        SortedMap<Integer, String> sortedMap = new TreeMap<>();
        sortedMap.put(21, "SJ");
        sortedMap.put(11, "PJ");
        sortedMap.put(13, "KJ");
        sortedMap.put(5, "TJ");
        System.out.println(sortedMap.headMap(13));
        System.out.println(sortedMap.tailMap(13));
        System.out.println(sortedMap.firstKey());
        System.out.println(sortedMap.lastKey());

        // Methods available in NavigableMap interface
        System.out.println("---------------------");
        NavigableMap<Integer, String> navigableMap = new TreeMap<>();
        navigableMap.put(1, "A");
        navigableMap.put(21, "B");
        navigableMap.put(23, "C");
        navigableMap.put(141, "D");
        navigableMap.put(25, "E");

        System.out.println(navigableMap.lowerEntry(23));
        System.out.println(navigableMap.lowerKey(23));
        System.out.println(navigableMap.floorEntry(24));
        System.out.println(navigableMap.floorKey(24));
        System.out.println(navigableMap.ceilingEntry(23));
        System.out.println(navigableMap.ceilingKey(23));
        System.out.println(navigableMap.higherEntry(23));
        System.out.println(navigableMap.higherKey(23));
        System.out.println(navigableMap.firstEntry());
        System.out.println(navigableMap.lastEntry());
        // System.out.println(navigableMap.pollFirstEntry());
        // System.out.println(navigableMap.pollLastEntry());
        System.out.println(navigableMap.descendingMap());
        System.out.println(navigableMap.navigableKeySet());
        System.out.println(navigableMap.descendingKeySet());
        System.out.println(navigableMap.headMap(23, true));
        System.out.println(navigableMap.tailMap(23, true));
    }
}
