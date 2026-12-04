package com.ohgiraffers.section12.dependency.example;

public class Application5 {

    public static void main(String[] args) {

        /*
         * 조립 코드
         *     객체를 만들고 서로 이어 주는 new를 main 앞부분 한 곳에 모은다. 이 부분을 조립 코드라고 한다.
         *     발송 방법을 바꾸려면 조립 코드의 첫 줄만 고친다.
         * */
        MessageSender sender = new SmsSender();
        Notifier notifier = new Notifier(sender);
        DailyReport report = new DailyReport(notifier);
        System.out.println("조립 완료");

        report.finish();
    }
}