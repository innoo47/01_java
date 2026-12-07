package com.ohgiraffers.section18.composite.basic.folder.start;

import java.util.ArrayList;
import java.util.List;

// TODO 단계 1: Item을 구현한다고 적고, size 위에 @Override를 붙인다
public class Folder implements Item {


    // TODO 단계 2: Item을 담는 목록 children과, Item 하나를 children에 넣는 add 메소드를 만든다
    private List<Item> children = new ArrayList<>();

    public void add(Item item) {
        children.add(item);
    }
    // TODO 단계 5: 옛 목록 두 개와 그 목록을 쓰는 메소드 세 개, size 안의 옛 반복문을 지운다

    @Override
    public int size() {
        int total = 0;
        for (Item child : children) {
            total = total + child.size();
        }
        // TODO 단계 3: 이 줄 위에 children을 도는 반복을 더한다
        return total;
    }
}