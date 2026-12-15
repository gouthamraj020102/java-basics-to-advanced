package com.javaconcepts.collections.collectionspart5.sortedmap;

import java.util.SortedMap;
import java.util.TreeMap;

public class Main {
    public static void main(String args[]) {
        SortedMap<Integer, String> sortedMap = new TreeMap<>();
        sortedMap.put(21, "SJ");
        sortedMap.put(11, "PJ");
        sortedMap.put(13, "KJ");
        sortedMap.put(5, "TJ");

        System.out.println("SortedMap: " + sortedMap);

        System.out.println("Head Map (13): " + sortedMap.headMap(13));
        System.out.println("Tail Map (13): " + sortedMap.tailMap(13));
        System.out.println("First Key: " + sortedMap.firstKey());
        System.out.println("Last Key: " + sortedMap.lastKey());
    }
}
