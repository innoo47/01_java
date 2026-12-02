package com.ohgiraffers.section09.facade.basic.parcel.start;

/* 파사드: 택배를 보내는 단계(배송비 → 송장 → 픽업)를 차례로 부른다. */
public class ShippingFacade {

    private LabelPrinter labelPrinter = new LabelPrinter();
    private PickupScheduler pickupScheduler = new PickupScheduler();

    public void send(Parcel parcel) {

        // TODO 단계 2: 아래 네 줄을 int fee = parcel.fee(); 한 줄로 바꾼다
        int fee = parcel.fee();
        System.out.println("배송비: " + parcel.getName() + " " + fee + "원");
        labelPrinter.print(parcel.getName());
        pickupScheduler.schedule(parcel.getName());
    }
}