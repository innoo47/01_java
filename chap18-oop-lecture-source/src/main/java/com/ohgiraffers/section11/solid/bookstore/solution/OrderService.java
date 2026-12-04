package com.ohgiraffers.section11.solid.bookstore.solution;

public class OrderService {

    private ReceiptPrinter receiptPrinter = new ReceiptPrinter();

    public void placeOrder(Customer customer, Product product, int quantity) {

        if (!product.canSell(quantity)) {
            System.out.println("주문 결과: 재고 부족");
            return;
        }

        int amount = product.getPrice() * quantity;
        int discount = amount * customer.getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (!product.needsShipping() || afterDiscount >= 30000) {
            shippingFee = 0;
        }
        System.out.println("결제 금액: " + (afterDiscount + shippingFee));
        System.out.println("배송비: " + shippingFee);
        receiptPrinter.print(product);

        product.sell(quantity);
        System.out.println("주문 결과: 완료");
    }
}