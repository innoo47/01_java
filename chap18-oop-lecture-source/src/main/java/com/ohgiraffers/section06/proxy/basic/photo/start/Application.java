package com.ohgiraffers.section06.proxy.basic.photo.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 앨범을 만들 때 사진 세 장을 모두 불러온다. 실제로 보는 사진은 한 장이다. */
        List<Image> album = new ArrayList<>();
        // TODO 단계 4: 아래 세 줄의 new Photo를 new LazyPhotoProxy로 바꾼다
        album.add(new LazyPhotoProxy("바다.jpg"));
        album.add(new LazyPhotoProxy("산.jpg"));
        album.add(new LazyPhotoProxy("강.jpg"));
        System.out.println("앨범 준비: " + album.size() + "장");

        System.out.println(album.get(1).show());
        System.out.println(album.get(1).show());
        System.out.println("불러온 횟수: " + Photo.getLoadCount());
    }
}