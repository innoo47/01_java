package com.ohgiraffers.section26.state.example;

/* 상태 패턴을 쓰기 전: 상태를 글자로 두고, 메소드마다 if로 행동을 고른다. */
public class PlainTicket {

    private String state = "결제 대기";

    public void pay() {
        if (state.equals("결제 대기")) {
            System.out.println("결제했다");
            state = "결제 완료";
        } else {
            System.out.println("이미 결제했다");
        }
    }

    public void issue() {
        if (state.equals("결제 완료")) {
            System.out.println("발권했다");
            state = "발권 완료";
        } else {
            System.out.println("발권할 수 없다: " + state);
        }
    }
}