package com.ohgiraffers.section07.decorator.basic.reader.start;

import java.io.BufferedReader;
import java.io.IOException;

/* 이 클래스는 고치지 않는다. 받은 BufferedReader에서 한 줄씩 읽어 출력하고, 읽은 줄 수를 돌려준다. */
public class LineCounter {

    public int count(BufferedReader reader) {
        int count = 0;
        try {
            String line = reader.readLine();
            while (line != null) {
                count++;
                System.out.println(count + "번째 줄: " + line);
                line = reader.readLine();
            }
        } catch (IOException e) {
            System.out.println("읽기 실패: " + e.getMessage());
        }
        return count;
    }
}