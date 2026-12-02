package com.ohgiraffers.section09.facade.bookstore.start;

import com.ohgiraffers.external.cardpay.CardPayClient;

public class CardPayAdapter {

    private CardPayClient cardPayClient = new CardPayClient();

    public boolean pay(Order order) {
        String approvalNo = cardPayClient.approve("1111-2222-3333-4444", order.getPrice());
        if (approvalNo == null) {
            return false;
        }
        System.out.println("결제 승인: " + approvalNo);
        return true;
    }
}