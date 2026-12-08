package com.ohgiraffers.section27.templatemethod.basic.kitchen.start;

public abstract class Cook {

    public final void cook() {
        System.out.println("손을 씻는다");
        System.out.println("재료를 씻는다");
        cut();
        heat();
        System.out.println("접시에 담는다");
    }

    protected abstract void cut();

    protected abstract void heat();



}
