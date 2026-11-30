package com.ohgiraffers.section04.singleton.bookstore.start;

public class OrderService {

    public static int orderSeq = 0;

    private ReceiptPrinter receiptPrinter = new ReceiptPrinter();

    public void placeOrder(Order order) {

        int amount = order.getBook().getPrice() * order.getQuantity();
        int discount = amount * order.getCustomer().getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (afterDiscount >= 30000) {
            shippingFee = 0;
        }
        System.out.println("결제 금액: " + (afterDiscount + shippingFee));
        System.out.println("배송비: " + shippingFee);

        orderSeq++;
        order.setOrderNo(orderSeq);
        String orderNo = "BK-" + String.format("%04d", order.getOrderNo());
        System.out.println("주문 번호: " + orderNo);

        receiptPrinter.print(order);
        System.out.println("주문 결과: 완료");
    }
}