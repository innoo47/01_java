package com.ohgiraffers.section08.observer.basic.studygroup.start;

import java.util.ArrayList;
import java.util.List;

/* 이 클래스는 고치지 않는다. 주체: 공지가 생기면 등록된 회원에게 차례로 알린다. */
public class StudyGroup {

    private List<NoticeListener> listeners = new ArrayList<>();

    public void addListener(NoticeListener listener) {
        listeners.add(listener);
    }

    public void removeListener(NoticeListener listener) {
        listeners.remove(listener);
    }

    public int memberCount() {
        return listeners.size();
    }

    public void announce(String message) {
        for (NoticeListener listener : listeners) {
            listener.onNotice(message);
        }
    }
}