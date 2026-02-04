package com.example.election.controller;

import com.example.election.service.FirstPageService;
import org.openapitools.api.ApiApi;
import org.openapitools.model.FirstPageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class ApiApiImpl implements ApiApi {

    private final FirstPageService firstPageService;

    public ApiApiImpl(FirstPageService firstPageService) {
        this.firstPageService = firstPageService;
    }

    @Override
    public ResponseEntity<FirstPageResponse> extractFirstPage(
            MultipartFile file) {

        return ResponseEntity.ok(
                firstPageService.extract(file)
        );
    }
}
