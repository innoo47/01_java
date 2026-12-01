package com.ohgiraffers.section06.proxy.bookstore.solution;

import java.util.ArrayList;
import java.util.List;

public class RemoteBookCatalog implements BookCatalog {

    private List<Book> books = new ArrayList<>();
    private int callCount = 0;

    public RemoteBookCatalog() {
        books.add(new Book("자바 설계 입문", 18000, 10));
        books.add(new Book("알고리즘 첫걸음", 22000, 3));
        books.add(new Book("테스트 주도 연습", 25000, 5));
    }

    public Book findByTitle(String title) {
        callCount++;
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    public String removeBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                books.remove(book);
                return "완료";
            }
        }
        return "없음";
    }

    public int getCallCount() {
        return callCount;
    }

    public int getBookCount() {
        return books.size();
    }
}