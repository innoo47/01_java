package com.ohgiraffers.section20.chain.example;

public class Application2 {

    public static void main(String[] args) {

        /* 책임 연쇄 패턴: 담당을 챗봇 → 상담원 → 팀장 순서로 잇고, 문의는 첫 담당에게만 넘긴다. */
        Chatbot chatbot = new Chatbot();
        Counselor counselor = new Counselor();
        TeamLeader teamLeader = new TeamLeader();
        chatbot.setNext(counselor);
        counselor.setNext(teamLeader);

        Handler desk = chatbot;
        desk.handle("배송 조회", 1);
        desk.handle("환불 요청", 2);
        desk.handle("결제 오류", 3);
    }
}