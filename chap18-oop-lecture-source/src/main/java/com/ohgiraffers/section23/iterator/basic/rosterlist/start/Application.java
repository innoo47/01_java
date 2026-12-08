package com.ohgiraffers.section23.iterator.basic.rosterlist.start;

public class Application {

    public static void main(String[] args) {

        Roster roster = new Roster();
        roster.add(new Student("김만덕", 90));
        roster.add(new Student("정약용", 75));
        roster.add(new Student("김유신", 82));

        StudentIterator iterator = roster.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next().describe());
        }
    }
}