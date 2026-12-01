package com.ohgiraffers.section07.decorator.basic.message.start;

public class Application {

    public static void main(String[] args) {

        /* 같은 안내 문구에 앞말 "[긴급] "과 뒷말 " - 고객센터"를 골라 붙이려 한다. PlainMessage는 고치지 않는다. */
        // TODO 단계 1: Message를 구현하고 감싼 문구 앞에 "[긴급] "을 붙이는 UrgentMessage를 만든다
        // TODO 단계 3: Message를 구현하고 감싼 문구 뒤에 " - 고객센터"를 붙이는 SignedMessage를 만든다
        Message plain = new PlainMessage();
        System.out.println("기본: " + plain.text());

        // TODO 단계 2: PlainMessage를 UrgentMessage로 감싸 "긴급: " 줄을 출력한다
        Message urgent = new UrgentMessage(new PlainMessage());
        System.out.println("긴급: " + urgent.text());
        // TODO 단계 4: PlainMessage를 SignedMessage로 감싸고, 그것을 다시 UrgentMessage로 감싸 "둘 다: " 줄을 출력한다
        Message both = new UrgentMessage(new SignedMessage(new PlainMessage()));
        System.out.println("둘 다: " + both.text());
    }
}