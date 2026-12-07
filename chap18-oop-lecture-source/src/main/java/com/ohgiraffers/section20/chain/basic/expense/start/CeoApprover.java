package com.ohgiraffers.section20.chain.basic.expense.start;

/* 마지막 결재자: 넘어온 결재를 모두 승인한다. 이 파일은 고치지 않는다. */
public class CeoApprover implements Approver {

    @Override
    public void approve(int amount) {
        System.out.println(amount + "원 결재: 대표 승인");
    }
}