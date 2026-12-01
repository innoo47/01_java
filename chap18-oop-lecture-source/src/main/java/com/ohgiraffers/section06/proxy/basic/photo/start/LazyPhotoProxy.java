package com.ohgiraffers.section06.proxy.basic.photo.start;

// TODO 단계 3: 클래스 선언에 implements Image를 붙이고, show 위에 @Override를 붙인다
public class LazyPhotoProxy implements Image {

    // TODO 단계 1: String 필드 name, Photo 필드 real, name을 받는 생성자를 만든다
    private String name;
    Photo real;

    public LazyPhotoProxy(String name) {
        this.name = name;
    }

    // TODO 단계 2: real이 null이면 그때 new Photo(name)을 만들고, real.show()를 돌려주는 String show()를 만든다
    @Override
    public String show() {
        if(real==null){
            real = new Photo(name);
        }
        return real.show();
    }
}