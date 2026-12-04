package com.ohgiraffers.section11.solid.basic.phone.start;

public class PhoneMasker {

    public String mask(String phone) {
        return phone.substring(0, 9) + "****";
    }

}
