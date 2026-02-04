package com.example.election.election;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;

public class PdfVoterExtractor {

    public static VoterPdfMeta extractVoterInfo(String pdfPath) {

        File pdfFile = new File(pdfPath);

        String voterType = detectGenderFromFileName(pdfFile);
        String voterArea = null;
        String voterTana = null;
        String voterCityCorporation = null;
        String voterUnion = null;

        try (PDDocument document = PDDocument.load(pdfFile)) {

            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setStartPage(1);
            stripper.setEndPage(1);

            String text = stripper.getText(document);

            for (String line : text.split("\\R")) {
                line = line.trim();
                System.out.println(line);
                if (voterArea == null && line.startsWith("ভাটার এলাকা")) {
                    voterArea = line.replace("ভাটার এলাকা", "").trim();
                   // break; // we already have both values
                }
                if(voterTana == null && line.startsWith("উপেজলা/থানা")) {
                    voterTana = line.replace("উপেজলা/থানা", "").trim();
                }
            }



        } catch (IOException e) {
            throw new RuntimeException("Failed to read PDF: " + pdfPath, e);
        }
        VoterPdfMeta data=new VoterPdfMeta();
        data.setVoterType(voterType);
        data.setVoterArea(voterArea);

        return data;
    }

    static String detectGenderFromFileName(File pdfFile) {

        String name = pdfFile.getName().toLowerCase();

        if (name.contains("female")) return "মহিলা";
        if (name.contains("male")) return "পুরুষ";

        return "অজানা";
    }
}
