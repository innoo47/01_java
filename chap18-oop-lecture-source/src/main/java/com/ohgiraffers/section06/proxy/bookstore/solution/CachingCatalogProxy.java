package com.ohgiraffers.section06.proxy.bookstore.solution;

import javax.xml.catalog.Catalog;
import java.util.HashMap;
import java.util.Map;

public class CachingCatalogProxy implements BookCatalog {

    private BookCatalog target;
    Map<String, Book> cache = new HashMap<>();

    public CachingCatalogProxy(BookCatalog target) {
        this.target = target;
    }


    @Override
    public Book findByTitle(String title) {
        if(!cache.containsKey(title)) {
            cache.put(title, target.findByTitle(title));
        }
        return cache.get(title);
    }

    @Override
    public String removeBook(String title) {
        return target.removeBook(title);
    }
}
