package com.ohgiraffers.section08.observer.basic.gameserver.start;

import java.util.ArrayList;
import java.util.List;

/* 이 클래스는 고치지 않는다. 주체: 공지를 등록 순서대로 리스너에게 알린다. */
public class GameServer {

    private List<ServerListener> listeners = new ArrayList<>();

    public void addListener(ServerListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ServerListener listener) {
        listeners.remove(listener);
    }

    public void broadcast(String message) {
        for (ServerListener listener : listeners) {
            listener.onMessage(message);
        }
    }
}