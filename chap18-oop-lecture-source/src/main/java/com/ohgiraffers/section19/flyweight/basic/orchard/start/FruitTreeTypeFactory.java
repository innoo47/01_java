package com.ohgiraffers.section19.flyweight.basic.orchard.start;

import java.util.HashMap;
import java.util.Map;

public class FruitTreeTypeFactory {

    // TODO 단계 1: 종류 이름별로 종류 객체를 저장해 둘 Map 필드를 더한다
    private int createdCount = 0;
    private Map<String, FruitTreeType> types = new HashMap<>();

    // TODO 단계 2: 저장해 둔 객체가 있으면 그 객체를 돌려주고, 없을 때만 새로 만들게 바꾼다
    public FruitTreeType getType(String name, String fruit) {
        if(!types.containsKey(name)) {
            types.put(name, new FruitTreeType(name, fruit));
            createdCount++;
        }
        return types.get(name);
    }

    public int getCreatedCount() {
        return createdCount;
    }
}