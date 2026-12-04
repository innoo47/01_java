package com.ohgiraffers.section12.dependency.basic.memo.start;

import java.util.ArrayList;
import java.util.List;

/* 메모를 목록에 담아 두는 저장소다. */
public class MemoryStore implements MemoStore {

    // TODO 단계 2: 선언 줄에 implements MemoStore를 붙이고, save와 count 위에 @Override를 단다
    private List<String> memos = new ArrayList<>();

    @Override
    public void save(String memo) {
        memos.add(memo);
        System.out.println("메모리 저장: " + memo);
    }

    @Override
    public int count() {
        return memos.size();
    }

    public void clear() {
        memos.clear();
    }
}