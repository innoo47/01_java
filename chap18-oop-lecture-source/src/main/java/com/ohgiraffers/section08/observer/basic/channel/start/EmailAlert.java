package com.ohgiraffers.section08.observer.basic.channel.start;

public class EmailAlert implements UploadListener {

    @Override
    public void onUpload(String title) {
        System.out.println("메일 알림: " + title);
    }
}