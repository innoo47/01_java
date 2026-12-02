package com.ohgiraffers.section08.observer.basic.news.start;

public class MailListener implements NewsListener {

    @Override
    public void onPublish(String headline) {
        System.out.println("메일 발송: " + headline);
    }
}