package com.example.election.controller;

import com.example.election.dtos.PdfOcrResult;
import com.example.election.model.BatchOcrResponse;
import com.example.election.service.BatchVoterListOcrService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/api/v1/voter-list")
public class VoterListBatchController {

    private final BatchVoterListOcrService service;

    public VoterListBatchController(
            BatchVoterListOcrService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/upload-zip",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public BatchOcrResponse uploadZip(
            @RequestParam("file") MultipartFile zipFile)
            throws Exception {

        File tempZip = File.createTempFile("upload_", ".zip");
        zipFile.transferTo(tempZip);

        List<PdfOcrResult> results =
                service.processZip(tempZip);

        results.forEach(result -> {System.out.println(result.toString());});

        return new BatchOcrResponse(results);
    }
}
