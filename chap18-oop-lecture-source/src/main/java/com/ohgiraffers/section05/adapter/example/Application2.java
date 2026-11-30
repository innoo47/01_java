package com.ohgiraffers.section05.adapter.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 클래스 어댑터
         *     외부 클래스를 물려받아서 맞춘다. 외부 클래스의 public 메소드도 함께 물려받는다.
         *     자바는 클래스를 하나만 물려받을 수 있으므로, 이미 다른 클래스를 물려받은 클래스는 이 방식을 쓸 수 없다.
         * */
        WeatherClassAdapter adapter = new WeatherClassAdapter();
        System.out.println("물려받은 메소드로 읽은 화씨: " + adapter.getTemperatureF());

        WeatherBoard board = new WeatherBoard();
        board.show(adapter);
    }
}