package com.ohgiraffers.section12.dependency.example;

public class DailyReport {

    private Notifier notifier;

    public DailyReport(Notifier notifier) {
        this.notifier = notifier;
    }

    public void finish() {
        notifier.notice("일일 보고서 완료");
    }
}