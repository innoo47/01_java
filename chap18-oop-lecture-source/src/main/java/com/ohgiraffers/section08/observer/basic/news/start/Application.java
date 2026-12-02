package com.ohgiraffers.section08.observer.basic.news.start;

public class Application {

    public static void main(String[] args) {

        /* 푸시 알림 서버에 문제가 생겼다. 푸시가 실패해도 메일과 사이트에는 기사가 나가야 한다. */
        NewsAgency agency = new NewsAgency();
        agency.addListener(new MailListener());
        agency.addListener(new PushListener());
        agency.addListener(new SiteListener());

        // TODO 단계 4: 통신사가 예외를 직접 처리하게 되었으므로, 이 try-catch를 걷어 내고 publish 한 줄만 남긴다
        agency.publish("폭설 주의보");
    }
}