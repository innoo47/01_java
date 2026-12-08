package com.ohgiraffers.section23.iterator.basic.roster.start;

public class Application {

    public static void main(String[] args) {

        Roster roster = new Roster();
        roster.add(new Student("김만덕", 90));
        roster.add(new Student("정약용", 75));
        roster.add(new Student("김유신", 82));

        // TODO 단계 3: 아래 for 반복을 roster.iterator()로 받은 순회 객체의 while 반복으로 바꾼다
        StudentIterator iterator = roster.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next().describe());
        }
    }
}