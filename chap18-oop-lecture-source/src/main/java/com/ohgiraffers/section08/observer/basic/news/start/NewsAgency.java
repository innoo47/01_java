package com.ohgiraffers.section08.observer.basic.news.start;

import java.util.ArrayList;
import java.util.List;

public class NewsAgency {

    private List<NewsListener> listeners = new ArrayList<>();

    public void addListener(NewsListener listener) {
        listeners.add(listener);
    }

    public void publish(String headline) {
        // TODO 단계 2: 아래 반복문 전체를 try로 감싸고, catch (RuntimeException e)에서 "알림 실패: " + e.getMessage()를 출력한다
        // TODO 단계 3: try-catch를 반복문 안으로 옮겨 listener.onPublish(headline); 한 줄만 감싼다
        for (NewsListener listener : listeners) {
            try {
                listener.onPublish(headline);
            } catch (RuntimeException e) {
                System.out.println("알림 실패:  " + e.getMessage());
            }
        }
    }
}