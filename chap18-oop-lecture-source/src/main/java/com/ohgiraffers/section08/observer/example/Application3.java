package com.ohgiraffers.section08.observer.example;

public class Application3 {

    public static void main(String[] args) {

        /*
         * 람다 리스너
         *     DeliveryListener는 메소드가 하나뿐인 인터페이스라서, 클래스를 만들지 않고 그 메소드 하나를 바로 적어 등록할 수 있다.
         *     status -> ... 는 "status를 받아서 화살표 오른쪽을 실행한다"는 뜻이다.
         * */
        DeliveryTracker tracker = new DeliveryTracker();
        tracker.addListener(new AppListener());
        tracker.addListener(status -> System.out.println("람다 알림: " + status));

        tracker.changeStatus("배송 출발");
    }
}