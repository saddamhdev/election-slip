package com.example.election.utility;


import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ZipExtractor {

    public static List<File> extractPdfFiles(File zipFile, Path outputDir)
            throws IOException {

        List<File> pdfFiles = new ArrayList<>();

        if (!Files.exists(outputDir)) {
            Files.createDirectories(outputDir);
        }

        try (ZipInputStream zis =
                     new ZipInputStream(new FileInputStream(zipFile))) {

            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {

                if (!entry.getName().toLowerCase().endsWith(".pdf")) {
                    continue;
                }

                Path outPath =
                        outputDir.resolve(Path.of(entry.getName()).getFileName());

                try (OutputStream os =
                             Files.newOutputStream(outPath)) {
                    zis.transferTo(os);
                }

                pdfFiles.add(outPath.toFile());
            }
        }

        return pdfFiles;
    }
}

