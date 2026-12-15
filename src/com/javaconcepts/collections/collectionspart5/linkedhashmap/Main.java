package com.javaconcepts.collections.collectionspart5.linkedhashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("----------- below is LinkedHashMap output -----------");

        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(1, "A");
        linkedHashMap.put(21, "B");
        linkedHashMap.put(23, "C");
        linkedHashMap.put(141, "D");
        linkedHashMap.put(25, "E");
        linkedHashMap.forEach((Integer key, String value) -> System.out.println(key + ": " + value));

        System.out.println("----------- below is normal hash map output -----------");

        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "A");
        hashMap.put(21, "B");
        hashMap.put(23, "C");
        hashMap.put(141, "D");
        hashMap.put(25, "E");
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // with ACCESS ORDER = TRUE
        System.out.println("----------- below is LinkedHashMap output with access order -----------");
        Map<Integer, String> linkedHashMapAccessOrder = new LinkedHashMap<>(16, 0.75f, true);
        linkedHashMapAccessOrder.put(1, "A");
        linkedHashMapAccessOrder.put(21, "B");
        linkedHashMapAccessOrder.put(23, "C");
        linkedHashMapAccessOrder.put(141, "D");
        linkedHashMapAccessOrder.put(25, "E");
        // accessing some data
        linkedHashMapAccessOrder.get(23);
        linkedHashMapAccessOrder.forEach((Integer key, String value) -> System.out.println(key + ": " + value));
    }
}
