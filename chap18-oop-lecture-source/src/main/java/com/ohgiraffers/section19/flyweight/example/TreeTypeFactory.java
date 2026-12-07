package com.ohgiraffers.section19.flyweight.example;

import java.util.HashMap;
import java.util.Map;

public class TreeTypeFactory {

    private Map<String, TreeType> types = new HashMap<>();
    private int createdCount = 0;

    public TreeType getType(String name, String color) {
        if (!types.containsKey(name)) {
            types.put(name, new TreeType(name, color));
            createdCount++;
        }
        return types.get(name);
    }

    public int getCreatedCount() {
        return createdCount;
    }
}