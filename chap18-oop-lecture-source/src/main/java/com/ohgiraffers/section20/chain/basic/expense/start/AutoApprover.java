package com.ohgiraffers.section20.chain.basic.expense.start;

public class AutoApprover implements Approver {

    private Approver next;

    public void setNext(Approver next) {
        this.next = next;
    }

    @Override
    public void approve(int amount) {
        if (amount <= 10000) {
            System.out.println(amount + "원 결재: 자동 승인");
        } else {
            next.approve(amount);
        }
    }
}
