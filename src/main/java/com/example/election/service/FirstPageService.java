package com.example.election.service;


import com.fasterxml.jackson.databind.JsonNode;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openapitools.model.FirstPageResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class FirstPageService {

    String API_PROMPT= """
            You are an expert in Bangla government voter list documents.
            
            Read the given voter list first page content and extract structured data.
            
            Rules:
            - Output MUST be valid JSON only
            - Do NOT add explanation or extra text
            - Normalize Bangla OCR spelling errors
            - Convert Bangla digits to English digits
            - Date format: YYYY-MM-DD
            - If a field is missing, use null
            
            JSON schema:
            {
              "country": "",
              "authority": "",
              "listType": "",
              "gender": "",
              "district": "",
              "upazila": "",
              "municipality": "",
              "wardNo": "",
              "voterArea": "",
              "voterAreaCode": "",
              "totalVoters": 0,
              "totalMaleVoters": 0,
              "publicationDate": ""
            }
            
            """;

    public FirstPageResponse extract(MultipartFile file) {

        try (PDDocument document = PDDocument.load(file.getInputStream())) {

            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setStartPage(1);
            stripper.setEndPage(1);

            String text = stripper.getText(document);

            // 👉 এখন এই text থেকে data বের করবো
            return parseFirstPage(text);

        } catch (Exception e) {
            throw new RuntimeException("Failed to read PDF first page", e);
        }
    }


    private FirstPageResponse parseFirstPage(String text) {
        System.out.println("===== FIRST PAGE TEXT =====");
        System.out.println(text);

        FirstPageResponse r = new FirstPageResponse();

        r.setCountry("বাংলাদেশ");
        r.setAuthority("নির্বাচন কমিশন");
        r.setListType("ভোটার তালিকা");

        //r.setGender(find(text, "পুরুষ|মহিলা"));

        r.setDistrict(find(text, "জেলা[:：]?\\s*(.+)"));
        r.setUpazila(find(text, "উপজেলা/থানা[:：]?\\s*(.+)"));
        r.setMunicipality(find(text, "পৌরসভা[:：]?\\s*(.+)"));

        r.setWardNo(find(text, "ওয়ার্ড নং[:：]?\\s*(\\d+)"));
        r.setVoterArea(find(text, "ভোটার এলাকা[:：]?\\s*(.+)"));
        r.setVoterAreaCode(find(text, "ভোটার এলাকার নম্বর[:：]?\\s*(\\d+)"));

        r.setTotalVoters(findInt(text, "মোট ভোটার সংখ্যা[:：]?\\s*(\\d+)"));
        r.setTotalMaleVoters(findInt(text, "মোট পুরুষ ভোটার সংখ্যা[:：]?\\s*(\\d+)"));

        r.setPublicationDate(findDate(text));

        return r;
    }
    private String find(String text, String regex) {
        Matcher m = Pattern.compile(regex).matcher(text);
        return m.find() ? m.group(1).trim() : null;
    }

    private Integer findInt(String text, String regex) {
        String v = find(text, regex);
        return v == null ? null : Integer.parseInt(v);
    }

    private LocalDate findDate(String text) {
        Matcher m = Pattern.compile("(\\d{2}/\\d{2}/\\d{4})").matcher(text);
        if (m.find()) {
            return LocalDate.parse(
                    m.group(1),
                    DateTimeFormatter.ofPattern("dd/MM/yyyy")
            );
        }
        return null;
    }

}
