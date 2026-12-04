package com.ohgiraffers.section12.dependency.basic.memo.start;

/* 저장소를 안에서 직접 만든다. 파일 저장소로 바꾸려면 이 클래스를 고쳐야 한다. */
public class MemoService {

    // TODO 단계 3: 필드 타입을 MemoStore로 바꾸고, 저장소를 생성자로 받는다(이어서 Application도 고친다)
    private MemoStore store;

    public MemoService(MemoStore store) {
        this.store = store;
    }

    public void write(String memo) {
        store.save(memo);
    }

    public void report() {
        System.out.println("저장된 메모 수: " + store.count());
    }
}