package com.example.securefileupload.dto;

public class DownloadUrlResponse {

    private String downloadUrl;

    public DownloadUrlResponse(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }
}