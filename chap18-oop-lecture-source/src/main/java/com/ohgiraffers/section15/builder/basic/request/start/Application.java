package com.ohgiraffers.section15.builder.basic.request.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 3: 요청 1과 요청 2를 RequestBuilder로 만들게 바꾼다
        Request request1 = new RequestBuilder("/orders")
                .method("POST")
                .header("로그인 토큰")
                .body("책 2권")
                .build();
        Request request2 = new RequestBuilder("/books").build();
        // TODO 단계 4: 주소 /reviews, 방식 POST, 본문 별점 5인 요청 3을 RequestBuilder로 더한다
        Request request3 = new RequestBuilder("/reviews")
                .method("POST")
                .body("별점 5")
                .build();

        System.out.println("요청 1: " + request1.describe());
        System.out.println("요청 2: " + request2.describe());
        System.out.println("요청 3: " + request3.describe());
    }
}