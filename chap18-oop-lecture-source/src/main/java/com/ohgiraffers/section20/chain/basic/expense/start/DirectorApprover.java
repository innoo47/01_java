package com.ohgiraffers.section20.chain.basic.expense.start;

/* 100만 원 이하를 승인하고, 넘으면 다음 결재자에게 넘긴다. 이 파일은 고치지 않는다. */
public class DirectorApprover implements Approver {

    private Approver next;

    public void setNext(Approver next) {
        this.next = next;
    }

    @Override
    public void approve(int amount) {
        if (amount <= 1000000) {
            System.out.println(amount + "원 결재: 부장 승인");
        } else {
            next.approve(amount);
        }
    }
}