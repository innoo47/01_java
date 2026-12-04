package com.ohgiraffers.section11.solid.basic.rectangle.start;

/* 정사각형은 너비와 높이가 같아야 하므로, 하나를 정하면 다른 하나도 같은 값으로 바꾼다. */
public class Square implements Shape {

    private int side;

    public Square(int side){
        this.side = side;
    }


    @Override
    public int area() {
        return side * side;
    }
}