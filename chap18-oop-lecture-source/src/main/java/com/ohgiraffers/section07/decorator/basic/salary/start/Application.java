package com.ohgiraffers.section07.decorator.basic.salary.start;

public class Application {

    public static void main(String[] args) {

        /* 지금 규칙: 기본급에 세금을 먼저 매기고, 수당은 세금을 뗀 뒤에 더한다. */
        Pay base = new BasePay();
        System.out.println("기본급: " + base.amount());

        // TODO 단계 1: 아래 감싸는 줄을 안쪽부터 읽어 계산 순서를 표에 적는다
        // TODO 단계 2: 새 규칙(세금은 수당까지 더한 금액에 매긴다)에 맞게 아래 줄의 감싸는 순서를 바꾼다
        Pay afterTax = new IncomeTax(new Allowance(new BasePay()));
        System.out.println("세후 급여: " + afterTax.amount());

        // TODO 단계 3: Pay를 구현하고 감싼 금액에 100000원을 더하는 MealAllowance를 만든다
        // TODO 단계 4: afterTax를 MealAllowance로 감싼 변수 total을 만들고 "실수령액: " 줄을 출력한다
        Pay total = new MealAllowance(afterTax);
        System.out.println("실수령액 : " + total.amount());
    }
}