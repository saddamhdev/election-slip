package com.example.election.service;

import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.regex.Pattern;

public class OpenAIImageOCR {

    // 🔐 API KEY from ENV
    private static final String OPENAI_API_KEY =
            System.getenv("OPENAI_API_KEY");

    private static final String OPENAI_URL =
            "https://api.openai.com/v1/responses";

    private static final String API_PROMPT = """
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

    // =========================
    // MAIN (for testing)
    // =========================
    public static void main(String[] args) throws Exception {

        String imagePath =
                "C:\\Users\\01957\\Downloads/tst.png";

        String base64Image = encodeImageToBase64(imagePath);

        String json = extractStructuredJson(base64Image);

        System.out.println("===== OCR RESULT =====");
        System.out.println(maskSensitiveData(json));
    }

    // =========================
    // IMAGE → BASE64 (RESIZE + JPEG)
    // =========================
    private static String encodeImageToBase64(String imagePath)
            throws Exception {

        BufferedImage original = ImageIO.read(new File(imagePath));
        if (original == null) {
            throw new RuntimeException("ImageIO could not read image: " + imagePath);
        }

        BufferedImage resized = resizeIfNeeded(original, 1600);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(resized, "jpg", baos);

        return Base64.getEncoder()
                .encodeToString(baos.toByteArray());
    }

    private static BufferedImage resizeIfNeeded(
            BufferedImage img, int maxWidth) {

        if (img.getWidth() <= maxWidth) return img;

        int newHeight =
                img.getHeight() * maxWidth / img.getWidth();

        Image scaled =
                img.getScaledInstance(
                        maxWidth,
                        newHeight,
                        Image.SCALE_SMOOTH
                );

        BufferedImage resized =
                new BufferedImage(
                        maxWidth,
                        newHeight,
                        BufferedImage.TYPE_INT_RGB
                );

        Graphics2D g = resized.createGraphics();
        g.drawImage(scaled, 0, 0, null);
        g.dispose();

        return resized;
    }

    // =========================
    // OPENAI OCR CALL
    // =========================
    private static String extractStructuredJson(String base64Image)
            throws Exception {

        OkHttpClient client = new OkHttpClient();

        String payload = """
{
  "model": "gpt-4.1-mini",
  "input": [
    {
      "role": "user",
      "content": [
        {
          "type": "input_text",
          "text": %s
        },
        {
          "type": "input_image",
          "image_url": "data:image/jpeg;base64,%s"
        }
      ]
    }
  ]
}
""".formatted(
                JSONObject.quote(API_PROMPT),
                base64Image
        );



        Request request = new Request.Builder()
                .url(OPENAI_URL)
                .post(RequestBody.create(
                        payload,
                        MediaType.parse("application/json")
                ))
                .addHeader(
                        "Authorization",
                        "Bearer " + OPENAI_API_KEY
                )
                .build();

        try (Response response =
                     client.newCall(request).execute()) {

            String body =
                    response.body() != null
                            ? response.body().string()
                            : "";

            if (!response.isSuccessful()) {
                System.err.println("❌ OpenAI Error Body:");
                System.err.println(body);
                throw new RuntimeException(
                        "OpenAI API error: " + response.code()
                );
            }

            JSONObject root = new JSONObject(body);

            // ✅ safest shortcut
            if (root.has("output_text")) {
                return root.getString("output_text");
            }

            // fallback (future-proof)
            JSONArray output = root.getJSONArray("output");
            for (int i = 0; i < output.length(); i++) {
                JSONObject msg = output.getJSONObject(i);
                if (!msg.has("content")) continue;

                JSONArray content = msg.getJSONArray("content");
                for (int j = 0; j < content.length(); j++) {
                    JSONObject block = content.getJSONObject(j);
                    if ("output_text".equals(block.optString("type"))) {
                        return block.getString("text");
                    }
                }
            }

            throw new RuntimeException("No OCR text returned");
        }
    }

    // =========================
    // MASK SENSITIVE DATA
    // =========================
    private static String maskSensitiveData(String text) {

        if (text == null) return null;

        String[] patterns = {
                "(?i)(password\\s*[:=]\\s*)(\\S+)",
                "(?i)(pin\\s*[:=]\\s*)(\\S+)",
                "(?i)(secret\\s*[:=]\\s*)(\\S+)",
                "(?i)(api[_-]?key\\s*[:=]\\s*)(\\S+)"
        };

        for (String pattern : patterns) {
            text = Pattern.compile(pattern)
                    .matcher(text)
                    .replaceAll("$1******");
        }
        return text;
    }

    // =========================
    // PDF ENTRY POINT
    // =========================
    public static String extractFromPdfFirstPage(File pdfFile)
            throws Exception {

        String base64Image =
                PdfFirstPageExtractor
                        .extractFirstPageAsBase64(pdfFile);

        return maskSensitiveData(
                extractStructuredJson(base64Image)
        );
    }
}
