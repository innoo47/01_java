package com.ohgiraffers.section06.proxy.basic.dictionary.start;

/* 다른 서버의 사전이라고 가정한다. 부를 때마다 원격 호출 수가 늘어난다. 이 파일은 고치지 않는다. */
public class RemoteDictionary implements Dictionary {

    private int callCount = 0;

    @Override
    public String meaning(String word) {
        callCount++;
        if (word.equals("apple")) {
            return "사과";
        } else if (word.equals("book")) {
            return "책";
        }
        return "(없음)";
    }

    public int getCallCount() {
        return callCount;
    }
}