package com.ohgiraffers.section20.chain.basic.inquiry.start;

// TODO 단계 1: 다음 담당을 담을 InquiryHandler 필드 next와, next를 받는 setNext(InquiryHandler next)를 만든다
public class DeliveryHandler implements InquiryHandler {

    private InquiryHandler next;

    @Override
    public void handle(String type) {
        if (type.equals("배송")) {
            System.out.println(type + " 문의: 배송 담당");
        } else {
            // TODO 단계 4: 이 줄을 next.handle(type);로 바꾼다
            next.handle(type);
        }
    }

    public void setNext(InquiryHandler next) {
        this.next = next;
    }
}