package com.ohgiraffers.section08.observer.basic.channel.start;

public class WatchLater implements UploadListener {
    @Override
    public void onUpload(String title) {
        System.out.println("나중에 볼 영상에 추가: " + title);
    }
}
