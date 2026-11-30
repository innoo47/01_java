package com.ohgiraffers.section06.proxy.basic.salesreport.start;

// TODO 단계 1: implements Report를 붙이고, Report 필드 target·String 필드 role·생성자·target에게 그대로 넘기는 view()를 만든다
public class AdminOnlyReportProxy implements Report{

    private Report target;
    private String role;

    public AdminOnlyReportProxy(Report target, String role) {
        this.target = target;
        this.role = role;
    }

    // TODO 단계 2: view()에서 role이 "ADMIN"이 아니면 "거부"를 돌려준다
    @Override
    public String view() {
        if(!role.equals("ADMIN")) {
            return "거부";
        }
        return target.view();
    }

}