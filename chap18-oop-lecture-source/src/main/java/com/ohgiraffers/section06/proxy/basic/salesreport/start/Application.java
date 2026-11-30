package com.ohgiraffers.section06.proxy.basic.salesreport.start;

public class Application {

    public static void main(String[] args) {

        /* 지금은 관리자든 직원이든 같은 보고서 객체를 바로 본다. */
        Report report = new SalesReport();
        // TODO 단계 3: 관리자용은 new AdminOnlyReportProxy(report, "ADMIN")으로 바꾼다
        Report adminView = new AdminOnlyReportProxy(report, "ADMIN");
        // TODO 단계 4: 직원용은 new AdminOnlyReportProxy(report, "STAFF")로 바꾼다
        Report staffView = new AdminOnlyReportProxy(report, "STAFF");

        System.out.println("관리자 조회: " + adminView.view());
        System.out.println("직원 조회: " + staffView.view());
    }
}