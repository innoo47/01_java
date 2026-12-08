package com.ohgiraffers.section23.iterator.example;

public class Application1 {

    public static void main(String[] args) {

        /*
         * 이터레이터 패턴을 쓰기 전: 명단이 안쪽 배열을 내주고, 쓰는 쪽이 번호로 돈다.
         * */
        PlainRoster roster = new PlainRoster();
        roster.add("김만덕");
        roster.add("정약용");

        roster.getNames()[0] = "박가짜";   // 받은 배열의 칸을 바꿨다

        for (int i = 0; i < roster.getCount(); i++) {
            System.out.println("학생: " + roster.getNames()[i]);
        }
    }
}