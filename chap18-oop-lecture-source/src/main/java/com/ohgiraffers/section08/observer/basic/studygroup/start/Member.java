package com.ohgiraffers.section08.observer.basic.studygroup.start;

public class Member implements NoticeListener {

    private String name;

    public Member(String name) {
        this.name = name;
    }

    @Override
    public void onNotice(String message) {
        System.out.println(name + " 알림: " + message);
    }
}