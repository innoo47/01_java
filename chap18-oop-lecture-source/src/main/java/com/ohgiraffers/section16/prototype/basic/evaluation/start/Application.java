package com.ohgiraffers.section16.prototype.basic.evaluation.start;

public class Application {

    public static void main(String[] args) {

        Survey first = new Survey("1회차 강의 평가", 5);
        // TODO 단계 2: 아래 줄을 first.copy()로 복사하는 줄과, 복사본의 제목을 2회차로 바꾸는 줄로 바꾼다
        Survey second = first.copy();
        second.changeTitle("2회차 강의 평가");

        first.print();
        second.print();
    }
}