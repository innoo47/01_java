package com.ohgiraffers.section20.chain.basic.filter.start;

/* 마지막 객체: 앞의 검사를 모두 통과한 요청의 화면을 보여 준다. 이 파일은 고치지 않는다. */
public class PageView implements Filter {

    @Override
    public void handle(String role, String path) {
        System.out.println("화면: " + path);
    }
}