package com.example.election.election;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;

public class ReadPdfFirstPage {

    public static void main(String[] args) {

        File pdfFile = new File("C:\\Users\\01957\\Downloads\\জয়পুরহাট-১\\জয়পুরহাট-১\\JOYPURHAT SADAR\\DHALAHAR\\380201/380201_com_416_female_without_photo_24_2025-11-24.pdf"); // 🔁 change path if needed
       // File pdfFile = new File("C:\\Users\\01957\\Downloads\\জয়পুরহাট-১\\জয়পুরহাট-১\\JOYPURHAT SADAR\\WARD NO-01\\380001/380001_com_216_female_without_photo_13_2025-11-24.pdf"); // 🔁 change path if needed
        try (PDDocument document = PDDocument.load(pdfFile)) {

            if (document.getNumberOfPages() == 0) {
                System.out.println("PDF has no pages!");
                return;
            }

            PDFTextStripper stripper = new PDFTextStripper();

            // ✅ Read ONLY first page
            stripper.setStartPage(1);
            stripper.setEndPage(1);

            String firstPageText = stripper.getText(document);

            System.out.println("===== FIRST PAGE TEXT =====");
            System.out.println(firstPageText);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

