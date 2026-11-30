package com.ohgiraffers.section06.proxy.basic.barcode.start;

public class Application {

    public static void main(String[] args) {

        /* 계산대에서 찍은 바코드 여섯 개를 차례로 조회한다. 같은 상품이 여러 번 나온다. */
        RemoteProductDb remote = new RemoteProductDb();
        // TODO 단계 2: remote 대신 new CachingProductDbProxy(remote)를 넘긴다
        ProductDb db = new CachingProductDbProxy(remote);

        int[] scanned = {8801, 8802, 8801, 8803, 8802, 8801};
        for (int code : scanned) {
            System.out.println(code + ": " + db.nameOf(code));
        }
        System.out.println("원격 호출 수: " + remote.getCallCount());
    }
}