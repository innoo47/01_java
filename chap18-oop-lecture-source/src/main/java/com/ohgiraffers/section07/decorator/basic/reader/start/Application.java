package com.ohgiraffers.section07.decorator.basic.reader.start;

import java.io.BufferedReader;
import java.io.StringReader;

public class Application {

    public static void main(String[] args) {

        /* StringReader는 글자를 하나씩 읽을 뿐이고 한 줄씩 읽는 기능이 없다. BufferedReader로 감싸서 그 기능을 더한다. */
        String text = "우유 1개\n식빵 2개\n달걀 10개";
        StringReader source = new StringReader(text);
        System.out.println("읽을 글자 수: " + text.length());

        // TODO 단계 1: source를 감싼 BufferedReader 변수 reader를 만든다
        BufferedReader reader = new BufferedReader(source);
        // TODO 단계 2: LineCounter 객체를 만들어 reader를 넘기고, 돌려받은 줄 수를 변수 count에 담는다
        LineCounter counter = new LineCounter();
        int count = counter.count(reader);
        // TODO 단계 3: "읽은 줄 수: " 줄을 출력한다
        System.out.println("읽은 줄 수: " + count);
    }
}