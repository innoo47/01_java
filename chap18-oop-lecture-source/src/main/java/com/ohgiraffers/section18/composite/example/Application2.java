package com.ohgiraffers.section18.composite.example;

public class Application2 {

    public static void main(String[] args) {

        /* 컴포지트 패턴: 파일과 폴더를 모두 Item으로 같은 목록에 넣고, size 하나로 센다. */
        Folder video = new Folder();
        video.add(new FileItem(900));
        Folder travel = new Folder();
        travel.add(new FileItem(300));
        travel.add(new FileItem(250));
        travel.add(video);

        System.out.println("여행 폴더 용량: " + travel.size() + "KB");
    }
}