package com.ohgiraffers.section27.templatemethod.basic.lunchbox.start;

public class Application {

    public static void main(String[] args) {

        /* 도시락 두 가지를 싼다. 새 도시락을 더해도 LunchBox는 고치지 않는다. */
        // TODO 단계 1: LunchBox를 물려받고 「생선구이를 담는다」를 출력하는 FishBox 클래스를 만든다
        System.out.println("[불고기 도시락]");
        new BulgogiBox().pack();

        System.out.println("[닭강정 도시락]");
        new ChickenBox().pack();
        // TODO 단계 2: 이 줄 아래에 생선 도시락을 싸는 줄을 넣는다
        System.out.println("[생선 도시락]");
        new FishBox().pack();
    }
}