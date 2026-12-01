package com.ohgiraffers.section07.decorator.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class Application3 {

    public static void main(String[] args) {

        /*
         * java.io 보조 스트림 다시 보기
         *     StringReader는 글자를 한 글자씩 읽는다. BufferedReader는 다른 Reader를 감싸서 한 줄씩 읽는 기능(readLine)을 더한다.
         *     파일을 읽을 때 쓰는 new BufferedReader(new FileReader(경로))도 같은 구조다.
         *     readLine은 더 읽을 줄이 없으면 null을 돌려준다. 읽다가 문제가 생기면 IOException이 나므로 try-catch로 감싼다.
         * */
        StringReader source = new StringReader("안녕하세요\n반갑습니다");
        BufferedReader reader = new BufferedReader(source);

        int count = 0;
        try {
            String line = reader.readLine();
            while (line != null) {
                count++;
                System.out.println(count + "번째 줄: " + line);
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("읽기 실패: " + e.getMessage());
        }
        System.out.println("읽은 줄 수: " + count);
    }
}