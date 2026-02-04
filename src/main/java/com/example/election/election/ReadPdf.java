package com.example.election.election;


import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.text.PDFTextStripper;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.example.election.election.PdfVoterExtractor.detectGenderFromFileName;
public class ReadPdf {

    // ===== OCR-safe regex patterns =====
    private static final Pattern DISTRICT_PATTERN =
            Pattern.compile("জলা[:：]?\\s*(.+)");

    private static final Pattern THANA_PATTERN =
            Pattern.compile("উপেজলা/থানা\\s*(.+)");

    private static final Pattern CITY_CORP_PATTERN =
            Pattern.compile("িসিট কেপােরশন/ পৗরসভা\\s*(.+)");

    private static final Pattern VOTER_AREA_PATTERN =
            Pattern.compile("ভাটার এলাকা\\s*(.+)");

    private static final Pattern TOTAL_VOTER_PATTERN =
            Pattern.compile("সবেমাট ভাটার সংখ া\\s*([০-৯0-9]+)");

    private static final Pattern FEMALE_VOTER_PATTERN =
            Pattern.compile("মাট মিহলা ভাটার সংখ া\\s*([০-৯0-9]+)");

    // =====================================================
    // 🔹 MAIN PUBLIC METHOD (this is what you will call)
    // =====================================================
    public static VoterPdfMeta readFirstPage(File pdfFile) {

        VoterPdfMeta meta = new VoterPdfMeta();
        meta.setVoterType(detectGenderFromFileName(pdfFile));

        try (PDDocument document = PDDocument.load(pdfFile)) {

            if (document.getNumberOfPages() == 0) {
                return meta;
            }

            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setStartPage(1);
            stripper.setEndPage(1);

            String text = stripper.getText(document);

            // 🔹 Normalize OCR text
            text = text
                    .replace("\u00A0", " ")
                    .replaceAll("[ ]{2,}", " ")
                    .trim();

            int lineNo = 0;

            for (String line : text.split("\\R")) {
                line = line.trim();
                lineNo++;

                if (line.isEmpty()) continue;

                // OCR reality: union line often comes by position
                if (lineNo == 9 && meta.getUnion() == null) {
                    meta.setUnion(line);
                }

                if (meta.getDistrict() == null)
                    meta.setDistrict(extract(line, DISTRICT_PATTERN));

                if (meta.getThana() == null)
                    meta.setThana(extract(line, THANA_PATTERN));

                if (meta.getCityCorporation() == null)
                    meta.setCityCorporation(extract(line, CITY_CORP_PATTERN));

                if (meta.getVoterArea() == null)
                    meta.setVoterArea(extract(line, VOTER_AREA_PATTERN));

                if (meta.getTotalVoter() == null)
                    meta.setTotalVoter(
                            banglaToEnglishDigit(
                                    extract(line, TOTAL_VOTER_PATTERN)
                            )
                    );

                if (meta.getFemaleVoter() == null)
                    meta.setFemaleVoter(
                            banglaToEnglishDigit(
                                    extract(line, FEMALE_VOTER_PATTERN)
                            )
                    );
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to read PDF: " + pdfFile.getAbsolutePath(), e
            );
        }

        return meta;
    }

    // ===== Helper: regex extractor =====
    private static String extract(String line, Pattern pattern) {
        Matcher m = pattern.matcher(line);
        return m.find() ? m.group(1).trim() : null;
    }

    // ===== Helper: Bangla → English digits =====
    private static String banglaToEnglishDigit(String s) {
        if (s == null) return null;

        return s
                .replace('০', '0')
                .replace('১', '1')
                .replace('২', '2')
                .replace('৩', '3')
                .replace('৪', '4')
                .replace('৫', '5')
                .replace('৬', '6')
                .replace('৭', '7')
                .replace('৮', '8')
                .replace('৯', '9');
    }


}
