package com.ohgiraffers.section11.solid.basic.rectangle.start;

public class Application {

    public static void main(String[] args) {

        /* Rectangle 자리에 Square를 넣고 너비 4, 높이 5를 정했다. Rectangle을 쓰는 쪽은 넓이 20을 기대한다. */
        // TODO 단계 2: 같은 패키지에 int area() 하나를 가진 인터페이스 Shape를 만든다
        // TODO 단계 3: Rectangle 선언 줄에 implements Shape를 붙인다
        Shape square = new Square(5);
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(4);
        rectangle.setHeight(5);

        System.out.println("정사각형 넓이: " + square.area());
        System.out.println("직사각형 넓이: " + rectangle.area());
    }
}