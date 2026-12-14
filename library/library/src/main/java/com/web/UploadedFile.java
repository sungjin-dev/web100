package com.web;

public class UploadedFile {
    private final String saved_fileName;
    private final String origin_fileName;
    private final String img_title;
    private final long size;
    
    public UploadedFile(String saved_fileName, String origin_fileName, String img_title, long size) {
        this.saved_fileName = saved_fileName;
        this.origin_fileName = origin_fileName;
        this.img_title = img_title;
        this.size = size;
    }

    public String getSaved_fileName() {
        return saved_fileName;
    }

    public String getOrigin_fileName() {
        return origin_fileName;
    }

    public String getImg_title() {
        return img_title;
    }

    public long getSize() {
        return size;
    }

    
}
