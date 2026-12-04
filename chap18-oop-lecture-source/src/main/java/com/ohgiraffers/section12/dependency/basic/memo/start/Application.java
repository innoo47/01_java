package com.ohgiraffers.section12.dependency.basic.memo.start;

public class Application {

    public static void main(String[] args) {

        /* 메모 두 개를 쓰고 저장된 수를 확인한다. 저장소를 파일 저장소로 바꾸려 한다. */
        // TODO 단계 1: MemoService가 부르는 메소드만 가진 인터페이스 MemoStore를 만든다
        // TODO 단계 4: MemoService에 넘기는 저장소를 FileStore로 바꾼다
        MemoService service = new MemoService(new FileStore());
        service.write("장보기");
        service.write("운동");
        service.report();
    }
}