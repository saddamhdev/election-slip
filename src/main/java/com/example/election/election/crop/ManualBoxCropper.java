package com.example.election.election.crop;

import com.example.election.election.ReadPdf;
import com.example.election.election.SlipLayout.VoterSlipComposer;
import com.example.election.election.VoterPdfMeta;
import com.example.election.election.matching.BanglaTextSimilarity;
import com.example.election.election.matching.ExcelVoterCenterReader;
import com.example.election.election.matching.VoterAreaCenter;
import com.example.election.election.matching.VoterCenterFinder;
import election.SlipLayout.SlipPdfGenerator;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ManualBoxCropper {
   static String asonName;
    public static void processAllPdf(
            File rootDir,
            List<VoterAreaCenter> centerList,
            File templateFile,
            File outputBaseDir
    ) throws Exception {


         processAllPdfs(rootDir, centerList, templateFile, outputBaseDir);

    }
    public static void processAllExel(
            File rootDir,
            List<VoterAreaCenter> centerList,
            File templateFile,
            File outputBaseDir
    ) throws Exception {

        // 🔹 generate XLSX report
        generateXLXSWithCenterList(rootDir, centerList, outputBaseDir);


    }

    public static void main(String[] args) throws Exception {

        File rootDir = new File(
                "D:\\NameToImageForDeligete\\election\\ason"
               // "D:\\NameToImageForDeligete\\election\\ason\\জয়পুরহাট-১\\JOYPURHAT SADAR\\saddam"

        );

        File excelFile = new File(
                "D:\\NameToImageForDeligete\\election\\voter center\\ভোট কেন্দ্রের তালিকা.xlsx"
        );

        File templateFile = new File(
                "D:\\NameToImageForDeligete\\election\\template2.jpg"
        );

        List<VoterAreaCenter> centerList =
                ExcelVoterCenterReader.read(excelFile);

        //generateXLXSWithCenterList(rootDir,centerList);

        processAllPdfs(rootDir, centerList, templateFile,null);


        System.out.println("✅ ALL PDFs processed successfully");


    }
    private static void generateXLXSWithCenterList(
            File dir,
            List<VoterAreaCenter> centerList,
            File outputBaseDir
    ) throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Voter Center Match");

        // 🔹 Header row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("voterPdf");
        header.createCell(1).setCellValue("PDF voterArea");
        header.createCell(2).setCellValue("EXEL voterArea");
        header.createCell(3).setCellValue("matched");
        header.createCell(4).setCellValue("centerNumber");
        header.createCell(5).setCellValue("centerName");
        header.createCell(6).setCellValue("centerType");
        header.createCell(7).setCellValue("EXEL Thana");
        header.createCell(8).setCellValue("PDF Thana");
        header.createCell(9).setCellValue("EXEL Municipality/Union");
        header.createCell(10).setCellValue("PDF Municipality/Union");

        AtomicInteger rowIndex = new AtomicInteger(1);

        // 🔹 Walk all nested files
        walkAndProcess(dir, centerList, sheet, rowIndex);

        // 🔹 Autosize columns
        for (int i = 0; i <= 10; i++) {
            sheet.autoSizeColumn(i);
        }

        // 📂 reports directory INSIDE job output
        File reportsDir = new File(outputBaseDir, "reports");
        reportsDir.mkdirs();

        // 📄 XLSX file
        File outFile = new File(
                reportsDir,
                asonName + "_center_match_report.xlsx"
        );

        try (FileOutputStream fos = new FileOutputStream(outFile)) {
            workbook.write(fos);
        }
        workbook.close();

        System.out.println("📊 XLSX report generated: " + outFile.getAbsolutePath());
    }

    private static void walkAndProcess(
            File dir,
            List<VoterAreaCenter> centerList,
            Sheet sheet,
            AtomicInteger rowIndex
    ) {

        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {

            if (file.isDirectory()) {
                walkAndProcess(file, centerList, sheet, rowIndex);
            }

            else if (file.getName().toLowerCase().endsWith(".pdf")) {
                processPdfForExcel(
                        file,
                        centerList,
                        sheet,
                        rowIndex
                );
            }
        }
    }
    private static void processPdfForExcel(
            File pdfFile,
            List<VoterAreaCenter> centerList,
            Sheet sheet,
            AtomicInteger rowIndex
    ) {
        try {

            asonName=
                    pdfFile.getParentFile()
                            .getParentFile()
                            .getParentFile()
                            .getParentFile()
                            .getName();

            VoterPdfMeta info =
                    ReadPdf.readFirstPage(
                            pdfFile
                    );
            System.out.println(info);

            String voterArea = info.getVoterArea();

            VoterAreaCenter centerInfo =
                    VoterCenterFinder.findCenter(
                            voterArea,
                            centerList
                    );
            if (centerInfo == null) {
                System.err.println(
                        "❌ Center not found for: " + info.getVoterArea()
                );
                Row row = sheet.createRow(rowIndex.getAndIncrement());

                row.createCell(0).setCellValue(
                        getPdfLocationFrom4thParent(pdfFile)
                );
                row.createCell(1).setCellValue(voterArea);

                if (centerInfo == null) {
                    row.createCell(2).setCellValue(" ");
                    row.createCell(3).setCellValue("NOTHING MATCH TO SHOW");
                    row.createCell(4).setCellValue(" ");
                    row.createCell(5).setCellValue(" ");
                    row.createCell(6).setCellValue(" ");
                    row.createCell(7).setCellValue(" ");
                    row.createCell(8).setCellValue(info.getThana());
                    row.createCell(9).setCellValue(" ");
                    row.createCell(10).setCellValue(info.getUnion());
                }

                return;
            }


            if ( voterTypeMatchesCenter(info.getVoterType(), centerInfo.getCenterType()) && BanglaTextSimilarity.isSimilar(info.getThana(), centerInfo.getThana()) ) {

                Row row = sheet.createRow(rowIndex.getAndIncrement());

                row.createCell(0).setCellValue(
                        getPdfLocationFrom4thParent(pdfFile)
                );
                row.createCell(1).setCellValue(voterArea);


                    row.createCell(2).setCellValue(centerInfo.getVoterArea());
                    row.createCell(3).setCellValue("YES");
                    row.createCell(4).setCellValue(centerInfo.getCenterNumber());
                    row.createCell(5).setCellValue(centerInfo.getCenterName());
                    row.createCell(6).setCellValue(centerInfo.getCenterType());
                    row.createCell(7).setCellValue(centerInfo.getThana());
                    row.createCell(8).setCellValue(info.getThana());
                    row.createCell(9).setCellValue(centerInfo.getUnion());
                    row.createCell(10).setCellValue(info.getUnion());

            }else{
                Row row = sheet.createRow(rowIndex.getAndIncrement());

                row.createCell(0).setCellValue(
                        getPdfLocationFrom4thParent(pdfFile)
                );
                row.createCell(1).setCellValue(voterArea);


                    row.createCell(2).setCellValue("");
                    row.createCell(3).setCellValue("NO");
                    row.createCell(4).setCellValue("");
                    row.createCell(5).setCellValue("");
                    row.createCell(6).setCellValue("");
                    row.createCell(7).setCellValue("");
                    row.createCell(8).setCellValue(info.getThana());
                    row.createCell(9).setCellValue(" ");
                    row.createCell(10).setCellValue(info.getUnion());

               // System.out.println(centerInfo);

                /*System.out.println(
                        "⛔ Skipped (Type mismatch) | PDF: " + pdfFile.getName()
                                + " | voterType=" + info.getVoterType()
                                + " | centerType=" + centerInfo.getCenterType()
                                + " | Thana=" + info.getThana()
                                + " | Union=" + info.getUnion()
                                + " | centerUnion=" + centerInfo.getUnion()
                );*/
                return;
            }



        } catch (Exception e) {
            System.err.println(
                    "❌ Failed to process PDF: " + pdfFile.getName()
            );
        }
    }
    private static String getPdfLocationFrom4thParent(File pdfFile) {

        File p1 = pdfFile.getParentFile();
        if (p1 == null) return pdfFile.getName();

        File p2 = p1.getParentFile();
        if (p2 == null) return p1.getName() + File.separator + pdfFile.getName();

        File p3 = p2.getParentFile();
        if (p3 == null) return p2.getName() + File.separator + p1.getName()
                + File.separator + pdfFile.getName();

        File p4 = p3.getParentFile();
        if (p4 == null) return p3.getName() + File.separator + p2.getName()
                + File.separator + p1.getName() + File.separator + pdfFile.getName();

        return p4.getName()
                + File.separator + p3.getName()
                + File.separator + p2.getName()
                + File.separator + p1.getName()
                + File.separator + pdfFile.getName();
    }


    private static void processAllPdfs(
            File dir,
            List<VoterAreaCenter> centerList,
            File templateFile,
            File outputBaseDir
    ) throws Exception {

        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {

            if (file.isDirectory()) {
                processAllPdfs(file, centerList, templateFile, outputBaseDir);
            }

            else if (file.getName().toLowerCase().endsWith(".pdf")) {
                processSinglePdf(
                        file,
                        centerList,
                        templateFile,
                        outputBaseDir
                );
            }
        }
    }

    private static void processSinglePdf(
            File pdfFile,
            List<VoterAreaCenter> centerList,
            File templateFile,
            File outputBaseDir
    ) throws Exception {

        System.out.println("➡ Processing: " + pdfFile.getAbsolutePath());

        // 📌 Ason name from folder
        String asonName =
                pdfFile.getParentFile()
                        .getParentFile()
                        .getParentFile()
                        .getParentFile()
                        .getName();

        String pdfBaseName = pdfFile.getName().replace(".pdf", "");

        // 📂 Job-scoped working folders
        File extractedBoxesRoot = new File(outputBaseDir, "extracted_boxes");
        File finalPagesRoot     = new File(outputBaseDir, "final_pages");
        File generatedPdfRoot   = new File(outputBaseDir, "generated_pdfs");

        extractedBoxesRoot.mkdirs();
        finalPagesRoot.mkdirs();
        generatedPdfRoot.mkdirs();

        File outDirBoxes  = new File(extractedBoxesRoot, pdfBaseName);
        File finalPagesDir = new File(finalPagesRoot, pdfBaseName);

        outDirBoxes.mkdirs();
        finalPagesDir.mkdirs();

        // 📌 Extract voter info
        VoterPdfMeta info = ReadPdf.readFirstPage(pdfFile);

        // 📌 Find center
        VoterAreaCenter centerInfo =
                VoterCenterFinder.findCenter(
                        info.getVoterArea(),
                        centerList
                );

        if (centerInfo == null) {
            System.err.println("❌ Center not found for: " + info.getVoterArea());
            return;
        }

        if (!voterTypeMatchesCenter(
                info.getVoterType(),
                centerInfo.getCenterType()
        )) {
            System.err.println(
                    "⛔ Skipped (Type mismatch) | PDF: " + pdfFile.getName()
            );
            return;
        }

        String centerName   = centerInfo.getCenterName();
        String centerNumber = centerInfo.getCenterNumber();

        // 📌 Crop boxes
        try (PDDocument doc = PDDocument.load(pdfFile)) {

            PDFRenderer renderer = new PDFRenderer(doc);
            int sr = 1;

            for (int page = 2; page < doc.getNumberOfPages(); page++) {

                int pageNumber = page + 1;
                BufferedImage pageImage =
                        renderer.renderImageWithDPI(page, 300);

                int boxIndex = 1;
                int yOffset  = (pageNumber == 3) ? 3 : 0;
                int skipBoxes = (pageNumber == 3) ? 3 : 0;

                for (CropBox box : VoterBoxTemplate.VOTER_BOXES) {

                    if (skipBoxes-- > 0) {
                        boxIndex++;
                        continue;
                    }

                    BufferedImage cropped =
                            pageImage.getSubimage(
                                    box.x,
                                    box.y + yOffset,
                                    box.width,
                                    box.height
                            );

                    ImageIO.write(
                            cropped,
                            "png",
                            new File(
                                    outDirBoxes,
                                    sr + "_p" + pageNumber + "_b" + boxIndex + ".png"
                            )
                    );

                    sr++;
                    boxIndex++;
                }
            }
        }

        // 📌 Compose slips
        VoterSlipComposer.compose(
                templateFile,
                outDirBoxes,
                finalPagesDir,
                asonName,
                info,
                centerName
        );

        // 📌 Final PDF (job-scoped)
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        File outputPdf = new File(
                generatedPdfRoot,
                centerNumber + "_"
                        + safeFileName(info.getVoterType()) + "_"
                        + safeFileName(centerName) + "_"
                        + timestamp + ".pdf"
        );

        SlipPdfGenerator.createPdfFromImages(finalPagesDir, outputPdf);

        // 📌 Aggregated PDF (job-scoped)
        File aggregatedRoot = new File(
                outputBaseDir,
                "AGGREGATED" + File.separator + asonName
        );
        aggregatedRoot.mkdirs();

        File aggregatePdf = new File(
                aggregatedRoot,
                centerNumber + "_" + safeFileName(centerName) + ".pdf"
        );

        appendToAggregatePdf(outputPdf, aggregatePdf);

        System.out.println("➕ Appended into aggregate: " + aggregatePdf.getName());
        System.out.println("✔ Done: " + outputPdf.getName());
    }


    private static void appendToAggregatePdf(File newPdf, File aggregatePdf) throws Exception {

        // If aggregate doesn't exist yet → just create it by copying pages
        if (!aggregatePdf.exists()) {
            try (PDDocument src = PDDocument.load(newPdf);
                 PDDocument dest = new PDDocument()) {

                for (int i = 0; i < src.getNumberOfPages(); i++) {
                    dest.importPage(src.getPage(i));
                }
                dest.save(aggregatePdf);
            }
            return;
        }

        // If exists → open, import pages, save
        try (PDDocument src = PDDocument.load(newPdf);
             PDDocument dest = PDDocument.load(aggregatePdf)) {

            for (int i = 0; i < src.getNumberOfPages(); i++) {
                dest.importPage(src.getPage(i));
            }
            dest.save(aggregatePdf);
        }
    }
    private static String normalize(String s) {
        if (s == null) return "";
        return s.trim().toLowerCase();
    }

    private static String safeFileName(String s) {
        if (s == null) return "UNKNOWN";
        return s.replaceAll("[\\\\/:*?\"<>|]", "_")
                .replaceAll("\\s+", " ")
                .trim();
    }


    private static boolean voterTypeMatchesCenter(
            String voterType,
            String centerType
    ) {
        if (voterType == null || centerType == null) {
            return false;
        }

        String vt = voterType.trim();
        String ct = centerType.trim();

        if (vt.isEmpty() || ct.isEmpty()) {
            return false;
        }

        // 🔹 Normalize (Bangla + English safe)
        vt = vt.toLowerCase();
        ct = ct.toLowerCase();

        // 🔹 Simple existence check
        return ct.contains(vt);
    }

}
