package com.ohgiraffers.section05.adapter.example;

/* 객체 어댑터: 외부 클래스의 객체를 필드로 가지고, 우리 인터페이스의 메소드 안에서 그 객체를 부른다. */
public class WeatherAdapter implements Weather {

    private FahrenheitWeatherApi api;

    public WeatherAdapter(FahrenheitWeatherApi api) {
        this.api = api;
    }

    @Override
    public int celsius() {
        return (api.getTemperatureF() - 32) * 5 / 9;
    }
}