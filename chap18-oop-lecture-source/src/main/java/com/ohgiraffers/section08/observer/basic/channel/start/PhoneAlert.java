package com.ohgiraffers.section08.observer.basic.channel.start;

public class PhoneAlert implements UploadListener {

    @Override
    public void onUpload(String title) {
        System.out.println("휴대폰 알림: " + title);
    }
}