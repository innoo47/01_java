package com.ohgiraffers.section09.facade.basic.library.start;

/* 이 파일은 고치지 않는다. */
public class BookShelf {

    public void lend(String title) {
        System.out.println("대출 처리: " + title);
    }

    public void receive(String title) {
        System.out.println("반납 처리: " + title);
    }
}