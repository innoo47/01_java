package com.ohgiraffers.section18.composite.example;

import java.util.ArrayList;
import java.util.List;

public class PlainFolder {

    private List<FileItem> files = new ArrayList<>();
    private List<PlainFolder> folders = new ArrayList<>();

    public void addFile(FileItem file) {
        files.add(file);
    }

    public void addFolder(PlainFolder folder) {
        folders.add(folder);
    }

    public int size() {
        int total = 0;
        for (FileItem file : files) {
            total = total + file.size();
        }
        for (PlainFolder folder : folders) {
            total = total + folder.size();
        }
        return total;
    }
}