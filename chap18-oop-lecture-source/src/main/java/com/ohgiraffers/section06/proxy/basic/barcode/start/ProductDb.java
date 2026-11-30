package com.ohgiraffers.section06.proxy.basic.barcode.start;

public interface ProductDb {

    /* 바코드 번호로 상품 이름을 돌려준다. */
    String nameOf(int code);
}