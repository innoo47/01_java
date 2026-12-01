package com.ohgiraffers.section06.proxy.bookstore.start;

public class OrderService {

    private RemoteBookCatalog catalog;

    public OrderService(RemoteBookCatalog catalog) {
        this.catalog = catalog;
    }

    public void placeOrder(Customer customer, String title, int quantity) {

        Book book = catalog.findByTitle(title);
        int amount = book.getPrice() * quantity;
        int discount = amount * customer.getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (afterDiscount >= 30000) {
            shippingFee = 0;
        }
        System.out.println("결제 금액: " + (afterDiscount + shippingFee));
        System.out.println("배송비: " + shippingFee);
        System.out.println("주문 결과: 완료");
    }
}