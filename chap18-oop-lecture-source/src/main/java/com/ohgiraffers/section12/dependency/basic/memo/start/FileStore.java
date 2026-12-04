package com.ohgiraffers.section12.dependency.basic.memo.start;

/* 메모를 파일에 저장하는 저장소라고 생각한다. 이 실습에서는 실제 파일을 만들지 않고 저장할 파일 이름만 출력한다. */
public class FileStore implements MemoStore {

    // TODO 단계 2: 선언 줄에 implements MemoStore를 붙이고, save와 count 위에 @Override를 단다
    private int saved = 0;

    @Override
    public void save(String memo) {
        saved = saved + 1;
        System.out.println("파일 저장: memo-" + saved + ".txt " + memo);
    }

    @Override
    public int count() {
        return saved;
    }
}