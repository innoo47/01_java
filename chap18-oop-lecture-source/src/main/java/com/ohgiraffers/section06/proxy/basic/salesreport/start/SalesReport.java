package com.ohgiraffers.section06.proxy.basic.salesreport.start;

/* 매출 보고서. 이 파일은 고치지 않는다. */
public class SalesReport implements Report {

    @Override
    public String view() {
        return "11월 매출 5200000원";
    }
}