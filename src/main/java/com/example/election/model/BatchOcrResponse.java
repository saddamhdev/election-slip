package com.example.election.model;

import com.example.election.dtos.PdfOcrResult;

import java.util.List;

public class BatchOcrResponse {

    private int totalFiles;
    private int success;
    private int failed;
    private List<PdfOcrResult> results;

    public BatchOcrResponse(List<PdfOcrResult> results) {
        this.results = results;
        this.totalFiles = results.size();
        this.success =
                (int) results.stream()
                        .filter(r -> "SUCCESS".equals(r.getStatus()))
                        .count();
        this.failed = totalFiles - success;
    }

    // getters
}
