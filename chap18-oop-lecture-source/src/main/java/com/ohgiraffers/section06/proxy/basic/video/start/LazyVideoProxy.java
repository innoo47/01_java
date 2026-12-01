package com.ohgiraffers.section06.proxy.basic.video.start;

public class LazyVideoProxy implements Video {

    private String title;
    private RealVideo real;

    public LazyVideoProxy(String title) {
        this.title = title;
    }

    @Override
    public String play() {
        if (real == null) {
            real = new RealVideo(title);
        }
        return real.play();
    }

    @Override
    public String title() {
        return title;
    }

}
