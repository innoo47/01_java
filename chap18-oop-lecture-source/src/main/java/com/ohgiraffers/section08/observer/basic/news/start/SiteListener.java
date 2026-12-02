package com.ohgiraffers.section08.observer.basic.news.start;

public class SiteListener implements NewsListener {

    @Override
    public void onPublish(String headline) {
        System.out.println("사이트 게시: " + headline);
    }
}