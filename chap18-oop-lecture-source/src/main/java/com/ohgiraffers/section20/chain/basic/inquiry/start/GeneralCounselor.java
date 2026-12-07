package com.ohgiraffers.section20.chain.basic.inquiry.start;

/* 마지막 담당: 넘어온 문의를 모두 받는다. 이 파일은 고치지 않는다. */
public class GeneralCounselor implements InquiryHandler {

    @Override
    public void handle(String type) {
        System.out.println(type + " 문의: 상담원");
    }
}