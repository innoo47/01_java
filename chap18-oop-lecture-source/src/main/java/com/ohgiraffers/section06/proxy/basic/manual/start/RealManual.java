package com.ohgiraffers.section06.proxy.basic.manual.start;

/* 제품 설명서 파일. 객체를 만들 때 바로 불러온다(불러오는 데 시간이 걸린다고 가정한다). 이 파일은 고치지 않는다. */
public class RealManual implements Manual {

    private static int loadCount = 0;
    private String product;

    public RealManual(String product) {
        this.product = product;
        loadCount++;
        System.out.println("설명서 불러오기: " + product);
    }

    @Override
    public String read() {
        return product + " 설명서 1쪽";
    }

    public static int getLoadCount() {
        return loadCount;
    }
}