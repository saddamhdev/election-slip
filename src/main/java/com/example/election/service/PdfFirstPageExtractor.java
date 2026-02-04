package com.example.election.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Base64;

public class PdfFirstPageExtractor {

    /**
     * Converts first page of a PDF into Base64 PNG image
     */
    public static String extractFirstPageAsBase64(File pdfFile) throws Exception {

        try (PDDocument document = PDDocument.load(pdfFile)) {

            PDFRenderer renderer = new PDFRenderer(document);

            // 🔍 DPI 300 is ideal for Bangla OCR
            BufferedImage image = renderer.renderImageWithDPI(
                    0,
                    300,
                    ImageType.RGB
            );

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);

            return Base64.getEncoder().encodeToString(baos.toByteArray());
        }
    }
}
