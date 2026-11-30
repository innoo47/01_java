package com.ohgiraffers.section06.proxy.basic.barcode.start;

import java.util.HashMap;
import java.util.Map;

public class CachingProductDbProxy implements ProductDb {

    ProductDb target;
    private Map<Integer, String> cache = new HashMap<Integer, String>();

    public CachingProductDbProxy(ProductDb target) {
        this.target = target;
    }

    @Override
    public String nameOf(int code) {
        if(!cache.containsKey(code)) {
            cache.put(code, target.nameOf(code));
        }
        return cache.get(code);
    }
}
