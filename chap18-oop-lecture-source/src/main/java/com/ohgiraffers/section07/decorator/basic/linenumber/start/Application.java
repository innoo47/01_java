package com.ohgiraffers.section07.decorator.basic.linenumber.start;

import java.io.IOException;
import java.io.LineNumberReader;
import java.io.StringReader;

public class Application {

    public static void main(String[] args) {

        /* 할 일 목록을 한 줄씩 읽는다. 감싸는 보조 스트림을 LineNumberReader로 바꿔 줄 번호를 붙인다. try-catch 줄은 그대로 둔다. */
        String todo = "빨래 널기\n장보기\n분리수거";
        StringReader source = new StringReader(todo);
        // TODO 단계 1: 아래 줄의 new BufferedReader(source)를 new LineNumberReader(source)로 바꾼다
        // TODO 단계 2: 아래 줄의 변수 타입 BufferedReader를 LineNumberReader로 바꾼다
        LineNumberReader reader = new LineNumberReader(source);

        try {
            String line = reader.readLine();
            while (line != null) {
                // TODO 단계 3: 아래 줄의 "- "를 reader.getLineNumber() + ". "로 바꾼다
                System.out.println(reader.getLineNumber() + ". " + line);
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("읽기 실패: " + e.getMessage());
        }
        // TODO 단계 4: 쓰지 않게 된 import 한 줄을 지운다
    }
}