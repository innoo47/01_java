package com.ohgiraffers.section10.strategy.basic.route.start;

public class Navigator {

    // TODO 단계 4: 쓰지 않게 된 mode 필드와 setMode를 지운다


    // TODO 단계 2: MoveStrategy 필드 strategy와 setStrategy(MoveStrategy strategy) 메소드를 만든다
    MoveStrategy strategy;

    public void setStrategy(MoveStrategy strategy) {
        this.strategy = strategy;
    }


    // TODO 단계 3: estimate의 본문을 strategy.minutes(km) 한 줄로 바꾸고, Application의 setMode 두 줄을 setStrategy로 바꾼다
    public int estimate(int km) {
        return strategy.minutes(km);
    }
}