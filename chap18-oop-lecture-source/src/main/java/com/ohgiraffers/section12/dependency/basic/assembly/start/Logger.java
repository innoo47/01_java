package com.ohgiraffers.section12.dependency.basic.assembly.start;

/* 기록을 남기는 객체. 몇 개가 만들어졌는지 센다. */
public class Logger {

    private static int createdCount = 0;

    public Logger() {
        createdCount = createdCount + 1;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public void log(String text) {
        System.out.println("[기록] " + text);
    }
}