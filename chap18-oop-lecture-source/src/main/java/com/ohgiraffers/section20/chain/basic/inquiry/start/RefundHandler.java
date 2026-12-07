package com.ohgiraffers.section20.chain.basic.inquiry.start;

public class RefundHandler implements InquiryHandler {

    private InquiryHandler next;

    public void setNext(InquiryHandler next) {
        this.next = next;
    }

    @Override
    public void handle(String type) {
        if(type.equals("환불")) {
            System.out.println("환불 문의: 환불 담당");
        } else {
            next.handle(type);
        }
    }
}
