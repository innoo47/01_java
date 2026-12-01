package com.ohgiraffers.section06.proxy.example;

import java.util.ArrayList;
import java.util.List;

public class Application4 {

    public static void main(String[] args) {

        /* 지연 로딩 프록시: 목록에는 세 권이 있지만 연 한 권만 미리보기를 불러온다. */
        List<Preview> previews = new ArrayList<>();
        previews.add(new LazyPreviewProxy("제주 여행기"));
        previews.add(new LazyPreviewProxy("집밥 요리책"));
        previews.add(new LazyPreviewProxy("우리 동네 산책"));
        System.out.println("목록 준비: " + previews.size() + "권");

        System.out.println(previews.get(1).show());
        System.out.println(previews.get(1).show());
        System.out.println("불러온 횟수: " + RealPreview.getLoadCount());
    }
}