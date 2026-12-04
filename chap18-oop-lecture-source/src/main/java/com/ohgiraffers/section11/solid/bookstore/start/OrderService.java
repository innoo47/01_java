package com.ohgiraffers.section11.solid.bookstore.start;

public class OrderService {

    private ReceiptPrinter receiptPrinter = new ReceiptPrinter();

    public void placeOrder(Customer customer, Book book, int quantity) {

        if (!(book instanceof EBook) && book.getStock() < quantity) {
            System.out.println("주문 결과: 재고 부족");
            return;
        }

        int amount = book.getPrice() * quantity;
        int discount = amount * customer.getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (book instanceof EBook || afterDiscount >= 30000) {
            shippingFee = 0;
        }
        System.out.println("결제 금액: " + (afterDiscount + shippingFee));
        System.out.println("배송비: " + shippingFee);
        receiptPrinter.print(book);

        if (!(book instanceof EBook)) {
            book.setStock(book.getStock() - quantity);
            System.out.println("남은 재고: " + book.getTitle() + " " + book.getStock());
        }
        System.out.println("주문 결과: 완료");
    }
}