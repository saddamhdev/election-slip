package com.example.election.election.SlipLayout;


import com.example.election.election.VoterPdfMeta;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class VoterSlipComposer {

    public static void main(String[] args) throws Exception {

        File templateFile = new File(
                "D:\\NameToImageForDeligete\\election\\template.jpg"
        );

        File boxesDir = new File(
                "D:\\NameToImageForDeligete\\election\\extracted_boxes"
        );

        File output = new File(
                "D:\\NameToImageForDeligete\\election\\final_page.png"
        );

        compose(templateFile, boxesDir, output, null, null, null);
    }

    public static void compose(
            File templateFile,
            File boxesDir,
            File outputDir,
            String asonName,
            VoterPdfMeta info,
            String centerName
    ) throws Exception {

        File[] boxFiles = boxesDir.listFiles(
                (dir, name) -> name.toLowerCase().endsWith(".png")
        );

        if (boxFiles == null || boxFiles.length == 0) {
            throw new RuntimeException("No box images found");
        }

        // 🔹 Sort all boxes
        Arrays.sort(boxFiles, (f1, f2) -> {
            int n1 = Integer.parseInt(f1.getName().split("_")[0]);
            int n2 = Integer.parseInt(f2.getName().split("_")[0]);
            return Integer.compare(n1, n2);
        });

        List<Rectangle> slots = election.SlipLayout.SlipLayout.SLOTS;
        int boxesPerPage = slots.size(); // = 8

        int totalPages =
                (int) Math.ceil(boxFiles.length / (double) boxesPerPage);

        // 🔤 Fonts (unchanged)
        Font valueFont = new Font("Kalpurush", Font.PLAIN, 20);

        for (int page = 0; page < totalPages; page++) {

            // 1️⃣ New template per page
            BufferedImage template = ImageIO.read(templateFile);
            Graphics2D g = template.createGraphics();

            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int start = page * boxesPerPage;
            int end = Math.min(start + boxesPerPage, boxFiles.length);

            // 2️⃣ Draw boxes for this page
            for (int i = start; i < end; i++) {

                BufferedImage box = ImageIO.read(boxFiles[i]);
                Rectangle slot = slots.get(i - start); // 👈 important

                g.drawImage(
                        box,
                        slot.x,
                        slot.y,
                        slot.width,
                        slot.height,
                        null
                );

                g.setColor(Color.BLACK);
                g.setFont(valueFont);

                int tx = slot.x + 25;
                int ty = slot.y + slot.height - 120 + 25;
                int valueX = tx + 140;

                g.drawString(asonName, valueX + 190, ty - 122);
                g.drawString(info.getVoterArea(), valueX -40, ty + 120);
                g.drawString(centerName, valueX -40, ty + 160);
            }

            g.dispose();

            // 3️⃣ Save page
            File outputFile = new File(
                    outputDir,
                    (page + 1)+"_voter_slip_page.png"
            );

            ImageIO.write(template, "png", outputFile);

            System.out.println("✔ Generated: " + outputFile.getName());
        }
    }




}