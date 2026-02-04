package com.example.election.dtos;

public class PdfOcrResult {

    private String fileName;
    private String status;   // SUCCESS / FAILED
    private String data;
    private String error;

    public static PdfOcrResult success(String fileName, String data) {
        PdfOcrResult r = new PdfOcrResult();
        r.fileName = fileName;
        r.status = "SUCCESS";
        r.data = data;
        return r;
    }

    public static PdfOcrResult failed(String fileName, String error) {
        PdfOcrResult r = new PdfOcrResult();
        r.fileName = fileName;
        r.status = "FAILED";
        r.error = error;
        return r;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

// getters

    @Override
    public String toString() {
        return "PdfOcrResult{" +
                "fileName='" + fileName + '\'' +
                ", status='" + status + '\'' +
                ", data='" + data + '\'' +
                ", error='" + error + '\'' +
                '}';
    }
}
