package com.ohgiraffers.section18.composite.basic.shortcut.start;

import java.util.ArrayList;
import java.util.List;

public class Folder implements Item {

    private List<Item> children = new ArrayList<>();

    public void add(Item item) {
        children.add(item);
    }

    @Override
    public int size() {
        int total = 0;
        for (Item child : children) {
            total = total + child.size();
        }
        return total;
    }
}