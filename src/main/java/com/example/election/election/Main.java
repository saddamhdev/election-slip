package com.example.election.election;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        String rootPath = "C:\\Users\\01957\\Downloads\\জয়পুরহাট-১";

        List<File> pdfFiles = new ArrayList<>();
        collectPdfFiles(new File(rootPath), pdfFiles);

        System.out.println("Total PDFs found: " + pdfFiles.size());
        System.out.println("----------------------------------");

        for (File pdf : pdfFiles) {

            try {
                VoterPdfMeta info = ReadPdf.readFirstPage(pdf);

                System.out.println("PDF: " + pdf.getName());
                System.out.println("ভাটার তািলকা: " + info.getVoterType());
                System.out.println("ভাটার এলাকা: " + info.getVoterArea());
                System.out.println("----------------------------------");

            } catch (Exception e) {
                System.err.println("Failed to process: " + pdf.getAbsolutePath());
            }
        }
    }

    // 🔁 Recursively collect all PDFs
    private static void collectPdfFiles(File folder, List<File> pdfFiles) {

        File[] files = folder.listFiles();
        if (files == null) return;

        for (File file : files) {

            if (file.isDirectory()) {
                collectPdfFiles(file, pdfFiles); // recursion
            } else if (file.getName().toLowerCase().endsWith(".pdf")) {
                pdfFiles.add(file);
            }
        }
    }
}
