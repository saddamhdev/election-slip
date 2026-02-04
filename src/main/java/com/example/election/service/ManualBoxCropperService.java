package com.example.election.service;


import com.example.election.election.crop.ManualBoxCropper;
import com.example.election.election.matching.ExcelVoterCenterReader;
import com.example.election.election.matching.VoterAreaCenter;


import java.io.File;
import java.util.List;

public class ManualBoxCropperService {

    /**
     * Entry point for Spring Boot job processing
     */
    public void processJob(
            File pdfRootDir,
            File excelFile,
            File templateFile,
            File outputDir
    ) throws Exception {

        // 1️⃣ Read center list
        List<VoterAreaCenter> centerList =
                ExcelVoterCenterReader.read(excelFile);

        // 2️⃣ Generate XLSX report + process PDFs
        ManualBoxCropper.processAllPdf(
                pdfRootDir,
                centerList,
                templateFile,
                outputDir
        );
    }
}
