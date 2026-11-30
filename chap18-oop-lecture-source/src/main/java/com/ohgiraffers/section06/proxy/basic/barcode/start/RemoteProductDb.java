package com.ohgiraffers.section06.proxy.basic.barcode.start;

/* 다른 서버의 상품 정보라고 가정한다. 부를 때마다 원격 호출 수가 늘어난다. 이 파일은 고치지 않는다. */
public class RemoteProductDb implements ProductDb {

    private int callCount = 0;

    @Override
    public String nameOf(int code) {
        callCount++;
        if (code == 8801) {
            return "생수";
        } else if (code == 8802) {
            return "우유";
        } else if (code == 8803) {
            return "라면";
        }
        return "(없음)";
    }

    public int getCallCount() {
        return callCount;
    }
}