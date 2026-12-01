package com.ohgiraffers.section06.proxy.basic.video.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 영상 목록에서 제목 세 개를 보여 준 뒤, 한 편만 재생한다. */
        List<Video> videos = new ArrayList<>();
        // TODO 단계 5: 아래 세 줄의 new RealVideo를 new LazyVideoProxy로 바꾼다
        videos.add(new LazyVideoProxy("요리 기초"));
        videos.add(new LazyVideoProxy("여행 기록"));
        videos.add(new LazyVideoProxy("기타 연주"));

        System.out.println("[목록]");
        for (Video video : videos) {
            System.out.println(video.title());
        }
        System.out.println("[재생]");
        System.out.println(videos.get(2).play());
        System.out.println("불러온 횟수: " + RealVideo.getLoadCount());
    }
}