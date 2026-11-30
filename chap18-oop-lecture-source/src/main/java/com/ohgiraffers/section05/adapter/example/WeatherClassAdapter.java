package com.ohgiraffers.section05.adapter.example;

/* 클래스 어댑터: 외부 클래스를 물려받고(extends), 우리 인터페이스를 구현한다(implements). */
public class WeatherClassAdapter extends FahrenheitWeatherApi implements Weather {

    //어댑터를 만들 때도 상속보다 위임(다른 객체를 필드로 갖고 그 객체에게 일을 시키는 방식)을 먼저 생각한다

    @Override
    public int celsius() {
        return (getTemperatureF() - 32) * 5 / 9;
    }
}