package com.example.election.service;

import com.example.election.config.PathConfig;
import com.example.election.election.crop.ManualBoxCropper;
import com.example.election.election.matching.ExcelVoterCenterReader;
import com.example.election.election.matching.VoterAreaCenter;
import com.example.election.model.JobStatus;
import com.example.election.utility.ZipUtil;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ElectionJobService {

    private final PathConfig pathConfig;

    // In-memory job status store (can move to DB later)
    private final Map<String, JobStatus> jobStatusMap =
            new ConcurrentHashMap<>();

    public ElectionJobService(PathConfig pathConfig) {
        this.pathConfig = pathConfig;
    }

    // 🔹 Called by Controller
    public String startJob(MultipartFile excel, MultipartFile pdfZip) {

        String jobId = "job-" + UUID.randomUUID();

        jobStatusMap.put(
                jobId,
                new JobStatus(JobStatus.State.PENDING, "Files uploaded, waiting to start")
        );

        try {
            File inputDir = pathConfig.inputDir(jobId);
            inputDir.mkdirs();

            // save Excel + ZIP only
            save(excel, new File(inputDir, "input.xlsx"));
            save(pdfZip, new File(inputDir, "pdfs.zip"));

        } catch (Exception e) {
            jobStatusMap.put(
                    jobId,
                    new JobStatus(JobStatus.State.FAILED, "Upload failed")
            );
            throw new RuntimeException(e);
        }

        return jobId;
    }


    public JobStatus getStatus(String jobId) {
        return jobStatusMap.get(jobId);
    }

    public File getResultZip(String jobId) {

        File outputDir = pathConfig.outputDir(jobId);
        File zip = new File(outputDir, "result.zip");

        return zip.exists() ? zip : null;
    }

    // 🔥 BACKGROUND EXECUTION
    @Async
    protected void runJobAsyncPdf(String jobId) {

        JobStatus status = jobStatusMap.get(jobId);

        try {
            status.set(JobStatus.State.RUNNING, "Preparing job folders");

            // 📂 Job directories
            File inputDir  = pathConfig.inputDir(jobId);
            File workDir   = pathConfig.workDir(jobId);
            File outputDir = pathConfig.outputDir(jobId);

            inputDir.mkdirs();
            workDir.mkdirs();
            outputDir.mkdirs();

            // 📄 Required input files (already uploaded)
            File excelFile    = new File(inputDir, "input.xlsx");
            File zipFile      = new File(inputDir, "pdfs.zip");
            File templateFile = new File(inputDir, "template.png");

            // ✅ Validate inputs
            if (!excelFile.exists()) {
                throw new RuntimeException("Excel file not uploaded");
            }
            if (!zipFile.exists()) {
                throw new RuntimeException("PDF ZIP not uploaded");
            }
            if (!templateFile.exists()) {
                throw new RuntimeException("Template image not uploaded");
            }

            status.set(JobStatus.State.RUNNING, "Extracting PDFs");

            // 📦 Unzip PDFs
            File pdfDir = new File(inputDir, "pdfs");
            ZipUtil.unzip(zipFile, pdfDir);

            status.set(JobStatus.State.RUNNING, "Reading Excel data");

            // 📊 Read Excel → center list
            List<VoterAreaCenter> centerList =
                    ExcelVoterCenterReader.read(excelFile);

            status.set(JobStatus.State.RUNNING, "Processing election data");

            // 🔹 Call core processing ONCE
            ManualBoxCropper.processAllPdf(
                    pdfDir,
                    centerList,
                    templateFile,
                    outputDir

            );

            status.set(JobStatus.State.RUNNING, "Zipping results");

            // 📦 Zip final output
            File resultZip = new File(outputDir, "result.zip");
            ZipUtil.zipDirectory(outputDir, resultZip);

            status.set(JobStatus.State.DONE, "Completed successfully");

        } catch (Exception e) {

            status.set(
                    JobStatus.State.FAILED,
                    "Error: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }


    // 🔥 BACKGROUND EXECUTION
    @Async
    protected void runJobAsyncExel(String jobId) {

        JobStatus status = jobStatusMap.get(jobId);

        try {
           // status.set(JobStatus.State.RUNNING, "Preparing job folders");

            // 📂 Job directories
            File inputDir  = pathConfig.inputDir(jobId);
            File workDir   = pathConfig.workDir(jobId);
            File outputDir = pathConfig.outputDir(jobId);

            inputDir.mkdirs();
            workDir.mkdirs();
            outputDir.mkdirs();

            // 📄 Required input files (already uploaded)
            File excelFile    = new File(inputDir, "input.xlsx");
            File zipFile      = new File(inputDir, "pdfs.zip");
            File templateFile = new File(inputDir, "template.png");

            // ✅ Validate inputs
            if (!excelFile.exists()) {
                throw new RuntimeException("Excel file not uploaded");
            }
            if (!zipFile.exists()) {
                throw new RuntimeException("PDF ZIP not uploaded");
            }


           // status.set(JobStatus.State.RUNNING, "Extracting PDFs");

            // 📦 Unzip PDFs
            File pdfDir = new File(inputDir, "pdfs");
            ZipUtil.unzip(zipFile, pdfDir);

           // status.set(JobStatus.State.RUNNING, "Reading Excel data");

            // 📊 Read Excel → center list
            List<VoterAreaCenter> centerList =
                    ExcelVoterCenterReader.read(excelFile);

           // status.set(JobStatus.State.RUNNING, "Processing election data");

            // 🔹 Call core processing ONCE
            ManualBoxCropper.processAllExel(
                    pdfDir,
                    centerList,
                    templateFile,
                    outputDir
            );

           // status.set(JobStatus.State.RUNNING, "Zipping results");

            // 📦 Zip final output
            File resultZip = new File(outputDir, "result.zip");
            ZipUtil.zipDirectory(outputDir, resultZip);

           // status.set(JobStatus.State.DONE, "Completed successfully");

        } catch (Exception e) {

            status.set(
                    JobStatus.State.FAILED,
                    "Error: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }


    private void save(MultipartFile file, File target) throws Exception {
        try (FileOutputStream fos = new FileOutputStream(target)) {
            fos.write(file.getBytes());
        }
    }

    public File getReportXlsx(String jobId) {

        File outDir = pathConfig.outputDir(jobId);

        File[] files = outDir.listFiles(
                f -> f.getName().endsWith(".xlsx")
        );

        return (files != null && files.length > 0) ? files[0] : null;
    }

    public File getPdfFile(String jobId, String fileName) {

        File outDir = pathConfig.outputDir(jobId);
        File pdf = new File(outDir, fileName);

        return pdf.exists() ? pdf : null;
    }

    public File getAggregatedPdf(String jobId, String fileName) {

        File aggDir = new File(
                pathConfig.outputDir(jobId),
                "AGGREGATED"
        );

        File pdf = new File(aggDir, fileName);
        return pdf.exists() ? pdf : null;
    }
    public File uploadTemplate(String jobId, MultipartFile template) throws Exception {

        JobStatus status = jobStatusMap.get(jobId);
        if (status == null) return null;

        File inputDir = pathConfig.inputDir(jobId);
        inputDir.mkdirs();

        String originalName = template.getOriginalFilename().toLowerCase();

        if (!(originalName.endsWith(".png") || originalName.endsWith(".jpg") || originalName.endsWith(".jpeg"))) {
            throw new IllegalArgumentException("Template must be PNG or JPG");
        }

        File templateFile = new File(inputDir, "template.png");

        try (FileOutputStream fos = new FileOutputStream(templateFile)) {
            fos.write(template.getBytes());
        }

        return templateFile;
    }
    public void startProcessingPdf(String jobId) {

        JobStatus status = jobStatusMap.get(jobId);
        if (status == null) {
            throw new IllegalArgumentException("Invalid jobId");
        }

        if (status.getState() != JobStatus.State.PENDING ) {
            throw new IllegalStateException("Job already started");
        }

        status.set(JobStatus.State.RUNNING, "Processing started");

        runJobAsyncPdf(jobId);
    }
    public void startProcessingExel(String jobId) {

        JobStatus status = jobStatusMap.get(jobId);
        if (status == null) {
            throw new IllegalArgumentException("Invalid jobId");
        }
        System.out.println("Starting Exel Processing for jobId: " + jobId);
        runJobAsyncExel(jobId);
    }

}
