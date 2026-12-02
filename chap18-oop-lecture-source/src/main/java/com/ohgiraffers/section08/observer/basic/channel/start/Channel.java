package com.ohgiraffers.section08.observer.basic.channel.start;

import java.util.ArrayList;
import java.util.List;

/* 이 클래스는 고치지 않는다. 주체: 새 영상이 올라오면 등록된 리스너에게 차례로 알린다. */
public class Channel {

    private List<UploadListener> listeners = new ArrayList<>();

    public void addListener(UploadListener listener) {
        listeners.add(listener);
    }

    public void upload(String title) {
        System.out.println("채널: " + title + " 업로드");
        for (UploadListener listener : listeners) {
            listener.onUpload(title);
        }
    }
}