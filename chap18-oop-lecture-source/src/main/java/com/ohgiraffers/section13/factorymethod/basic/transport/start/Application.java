package com.ohgiraffers.section13.factorymethod.basic.transport.start;

public class Application {

    public static void main(String[] args) {

        /* 경로마다 다른 운송 수단으로 상자를 나른다. 지금은 Logistics가 경로 글자로 운송 수단을 고른다. */
        // TODO 단계 2: 같은 패키지에 Logistics를 물려받는 RoadLogistics(트럭)와 SeaLogistics(배) 클래스를 만든다
        // TODO 단계 3: 아래 두 줄의 new Logistics(…)를 new RoadLogistics()와 new SeaLogistics()로 바꾼다
        Logistics road = new RoadLogistics();
        Logistics sea = new SeaLogistics();

        road.planDelivery("노트북");
        sea.planDelivery("냉장고");
    }
}