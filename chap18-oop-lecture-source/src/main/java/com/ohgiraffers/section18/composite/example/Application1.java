package com.ohgiraffers.section18.composite.example;

public class Application1 {

    public static void main(String[] args) {

        PlainFolder video = new PlainFolder();
        video.addFile(new FileItem(900));
        PlainFolder travel = new PlainFolder();
        travel.addFile(new FileItem(300));
        travel.addFile(new FileItem(250));
        travel.addFolder(video);

        System.out.println("여행 폴더 용량: " + travel.size() + "KB");
    }
}