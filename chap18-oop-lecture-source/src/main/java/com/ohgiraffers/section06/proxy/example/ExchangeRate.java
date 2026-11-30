package com.ohgiraffers.section06.proxy.example;

public interface ExchangeRate {

    /* 통화 1단위가 몇 원인지 돌려준다. */
    int rate(String currency);
}