package com.example.election.service;

import com.example.election.dtos.PdfOcrResult;
import com.example.election.utility.ZipExtractor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Service
public class BatchVoterListOcrService {

    public List<PdfOcrResult> processZip(File zipFile) throws Exception {

        Path tempDir = Files.createTempDirectory("election_pdf_");

        List<File> pdfFiles =
                ZipExtractor.extractPdfFiles(zipFile, tempDir);

        List<PdfOcrResult> results = new ArrayList<>();

        for (File pdf : pdfFiles) {

            try {
                String json =
                        OpenAIImageOCR.extractFromPdfFirstPage(pdf);
                System.out.println(json);

                results.add(
                        PdfOcrResult.success(pdf.getName(), json)
                );

            } catch (Exception e) {

                results.add(
                        PdfOcrResult.failed(
                                pdf.getName(),
                                e.getMessage()
                        )
                );
            }
        }

        return results;
    }
}

