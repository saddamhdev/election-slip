package com.example.election.controller;

import com.example.election.model.JobStatus;
import com.example.election.service.ElectionJobService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final ElectionJobService jobService;

    public JobController(ElectionJobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/{jobId}/startPdf")
    public ResponseEntity<?> startProcessing(@PathVariable String jobId) {

        try {
            jobService.startProcessingPdf(jobId);
            return ResponseEntity.ok(
                    Map.of(
                            "jobId", jobId,
                            "status", "PROCESSING_STARTED"
                    )
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }
    @PostMapping("/{jobId}/startExel")
    public ResponseEntity<?> startProcessingExel(@PathVariable String jobId) {

        try {
            jobService.startProcessingExel(jobId);
            return ResponseEntity.ok(
                    Map.of(
                            "jobId", jobId,
                            "status", "PROCESSING_STARTED"
                    )
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * 1️⃣ Upload Excel + PDF ZIP and start job
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> startJob(
            @RequestParam("excel") MultipartFile excelFile,
            @RequestParam("pdfZip") MultipartFile pdfZip
    ) {

        // 🔒 basic validation
        if (excelFile.isEmpty() || pdfZip.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Files must not be empty"));
        }

        if (!excelFile.getOriginalFilename().endsWith(".xlsx")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Excel file must be .xlsx"));
        }

        if (!pdfZip.getOriginalFilename().endsWith(".zip")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "PDF file must be a .zip"));
        }

        String jobId = jobService.startJob(excelFile, pdfZip);

        return ResponseEntity.ok(
                Map.of(
                        "jobId", jobId,
                        "status", "STARTED"
                )
        );
    }

    /**
     * 2️⃣ Check job status
     */
    @GetMapping("/{jobId}")
    public ResponseEntity<?> getStatus(@PathVariable String jobId) {

        JobStatus status = jobService.getStatus(jobId);

        if (status == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                Map.of(
                        "jobId", jobId,
                        "status", status.getState(),
                        "message", status.getMessage()
                )
        );
    }

    /**
     * 3️⃣ Download ALL outputs as ZIP
     */
    @GetMapping("/{jobId}/download")
    public ResponseEntity<?> downloadResult(@PathVariable String jobId) {

        File zip = jobService.getResultZip(jobId);

        if (zip == null || !zip.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + zip.getName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(zip);
    }

    @GetMapping("/{jobId}/download/report")
    public ResponseEntity<?> downloadReport(@PathVariable String jobId) {

        File report = jobService.getReportXlsx(jobId);

        if (report == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + report.getName() + "\"")
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                        )
                )
                .body(report);
    }
    @GetMapping("/{jobId}/download/pdf/{fileName}")
    public ResponseEntity<?> downloadPdf(
            @PathVariable String jobId,
            @PathVariable String fileName
    ) {

        File pdf = jobService.getPdfFile(jobId, fileName);

        if (pdf == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + pdf.getName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping("/{jobId}/download/aggregated/{fileName}")
    public ResponseEntity<?> downloadAggregatedPdf(
            @PathVariable String jobId,
            @PathVariable String fileName
    ) {

        File pdf = jobService.getAggregatedPdf(jobId, fileName);

        if (pdf == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + pdf.getName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @PostMapping(
            value = "/{jobId}/template",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadTemplate(
            @PathVariable String jobId,
            @RequestParam("template") MultipartFile template
    ) {
        try {
            if (template.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Template file is empty"));
            }

            File saved = jobService.uploadTemplate(jobId, template);

            if (saved == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(
                    Map.of(
                            "jobId", jobId,
                            "template", "uploaded"
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to upload template"));
        }
    }


}
