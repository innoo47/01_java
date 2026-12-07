package com.ohgiraffers.section20.chain.basic.inquiry.start;

public class Application {

    public static void main(String[] args) {

        /* 지금은 배송 담당 혼자 모든 문의를 받는다. */
        // TODO 단계 2: DeliveryHandler와 같은 모양으로 환불 문의를 맡는 RefundHandler 클래스를 만든다
        DeliveryHandler delivery = new DeliveryHandler();
        // TODO 단계 3: 환불 담당과 상담원 객체를 만들고, 배송 담당 → 환불 담당 → 상담원 순서로 잇는다
        RefundHandler refund = new RefundHandler();
        GeneralCounselor counselor = new GeneralCounselor();
        delivery.setNext(refund);
        refund.setNext(counselor);

        InquiryHandler desk = delivery;
        desk.handle("배송");
        desk.handle("환불");
        desk.handle("회원");
    }
}