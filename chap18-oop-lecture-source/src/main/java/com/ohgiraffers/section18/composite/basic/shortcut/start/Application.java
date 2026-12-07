package com.ohgiraffers.section18.composite.basic.shortcut.start;

public class Application {

    public static void main(String[] args) {

        Folder video = new Folder();
        video.add(new FileItem("일출.mp4", 900));
        // TODO 단계 2: 영상 폴더에 바로 가기 「일출 바로 가기」를 더한다
        video.add(new Shortcut("일출 바로 가기"));

        Folder travel = new Folder();
        travel.add(new FileItem("바다.jpg", 300));
        travel.add(new FileItem("산.jpg", 250));
        travel.add(video);

        System.out.println("영상 폴더 용량: " + video.size() + "KB");
        System.out.println("여행 폴더 용량: " + travel.size() + "KB");
    }
}