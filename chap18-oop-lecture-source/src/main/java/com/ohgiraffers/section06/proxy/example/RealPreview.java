package com.ohgiraffers.section06.proxy.example;

/* 미리보기 본문을 불러오는 데 시간이 걸린다고 가정한다. 객체를 만들 때 바로 불러온다. */
public class RealPreview implements Preview {

    private static int loadCount = 0;

    private String title;

    public RealPreview(String title) {
        this.title = title;
        loadCount++;
        System.out.println("미리보기 불러오기: " + title);
    }

    @Override
    public String show() {
        return title + " 미리보기 1~10쪽";
    }

    public static int getLoadCount() {
        return loadCount;
    }
}