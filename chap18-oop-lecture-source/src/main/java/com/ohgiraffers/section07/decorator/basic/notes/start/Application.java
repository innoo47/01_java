package com.ohgiraffers.section07.decorator.basic.notes.start;

import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.Reader;

public class Application {

    public static void main(String[] args) {

        /* 읽을 곳을 문자열에서 글자 배열로 바꾼다. BufferedReader로 감싸는 줄과 MemoReader는 그대로 둔다. */
        String memo = "회의 10시\n자료 준비\n점심 약속";
        // TODO 단계 1: memo를 글자 배열로 바꾼 변수 letters를 만들고, "글자 수: " 줄을 출력한다
        char[] letters = memo.toCharArray();
        System.out.println("글자 수 : " + letters.length);
        // TODO 단계 2: 아래 줄의 new StringReader(memo)를 new CharArrayReader(letters)로 바꾼다
        Reader source = new CharArrayReader(letters);
        BufferedReader reader = new BufferedReader(source);

        MemoReader memoReader = new MemoReader();
        int count = memoReader.readAll(reader);
        System.out.println("읽은 줄 수: " + count);
        // TODO 단계 3: 쓰지 않게 된 import 한 줄을 지운다
    }
}