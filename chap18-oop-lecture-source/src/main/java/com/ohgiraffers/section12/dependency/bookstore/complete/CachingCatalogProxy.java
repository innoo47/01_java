package com.ohgiraffers.section12.dependency.bookstore.complete;

import java.util.HashMap;
import java.util.Map;

public class CachingCatalogProxy implements BookFinder {

    private BookFinder target;
    private Map<String, Product> cache = new HashMap<>();

    public CachingCatalogProxy(BookFinder target) {
        this.target = target;
    }

    @Override
    public Product findByTitle(String title) {
        if (cache.containsKey(title)) {
            return cache.get(title);
        }
        Product product = target.findByTitle(title);
        cache.put(title, product);
        return product;
    }
}
