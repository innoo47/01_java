package com.ohgiraffers.section12.dependency.bookstore.complete;

public class FreeOverShipping implements ShippingPolicy {

    private int freeOver;
    private int fee;

    public FreeOverShipping(int freeOver, int fee) {
        this.freeOver = freeOver;
        this.fee = fee;
    }

    @Override
    public int fee(int afterDiscount, Product product) {
        if (!product.needsShipping() || afterDiscount >= freeOver) {
            return 0;
        }
        return fee;
    }
}
