package com.ohgiraffers.section18.composite.basic.folder.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 4: 항목을 넣는 줄을 모두 add로 바꾼다
        Folder video = new Folder();
        video.add(new FileItem("일출.mp4", 900));

        Folder travel = new Folder();
        travel.add(new FileItem("바다.jpg", 300));
        travel.add(new FileItem("산.jpg", 250));
        travel.add(video);

        System.out.println("영상 폴더 용량: " + video.size() + "KB");
        System.out.println("여행 폴더 용량: " + travel.size() + "KB");
    }
}