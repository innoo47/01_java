package com.ohgiraffers.section06.proxy.example;

/* 지연 로딩 프록시: 처음 show()를 부를 때 RealPreview를 만든다. 보지 않은 책은 불러오지 않는다. */
public class LazyPreviewProxy implements Preview {

    private String title;
    private RealPreview real;

    public LazyPreviewProxy(String title) {
        this.title = title;
    }

    @Override
    public String show() {
        if (real == null) {
            real = new RealPreview(title);
        }
        return real.show();
    }
}