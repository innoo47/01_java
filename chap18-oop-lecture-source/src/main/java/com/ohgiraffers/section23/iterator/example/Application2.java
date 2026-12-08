package com.ohgiraffers.section23.iterator.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 이터레이터 패턴: 명단이 순회 객체를 내주고, 쓰는 쪽은 hasNext와 next로만 하나씩 꺼낸다.
         * */
        Roster roster = new Roster();
        roster.add("김만덕");
        roster.add("정약용");

        NameIterator iterator = roster.iterator();
        while (iterator.hasNext()) {
            System.out.println("학생: " + iterator.next());
        }
    }
}