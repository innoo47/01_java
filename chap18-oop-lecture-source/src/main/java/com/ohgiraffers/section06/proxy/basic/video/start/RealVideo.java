package com.ohgiraffers.section06.proxy.basic.video.start;

/* 큰 영상 파일. 객체를 만들 때 바로 불러온다(불러오는 데 시간이 걸린다고 가정한다). 이 파일은 고치지 않는다. */
public class RealVideo implements Video {

    private static int loadCount = 0;
    private String title;

    public RealVideo(String title) {
        this.title = title;
        loadCount++;
        System.out.println("영상 불러오기: " + title);
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public String play() {
        return title + " 재생 중";
    }

    public static int getLoadCount() {
        return loadCount;
    }
}