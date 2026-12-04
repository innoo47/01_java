package com.ohgiraffers.section12.dependency.example;

public class Application3 {

    public static void main(String[] args) {

        /* EmailOnlyNotifier는 EmailSender라는 구체 클래스에 묶여 있다. */
        EmailOnlyNotifier notifier = new EmailOnlyNotifier();
        notifier.notice("안녕하세요");
    }
}