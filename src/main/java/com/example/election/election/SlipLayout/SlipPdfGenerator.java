package election.SlipLayout;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class SlipPdfGenerator {

    public static void createPdfFromImages(
            File inputDir,
            File outputPdf
    ) throws Exception {

        File[] imageFiles = inputDir.listFiles(
                (dir, name) ->
                        name.toLowerCase().endsWith(".png") ||
                                name.toLowerCase().endsWith(".jpg")
        );

        if (imageFiles == null || imageFiles.length == 0) {
            throw new RuntimeException("No images found in: " + inputDir);
        }

        // 🔹 Sort images by name
        Arrays.sort(imageFiles, (f1, f2) -> {
            int n1 = Integer.parseInt(f1.getName().split("_")[0]);
            int n2 = Integer.parseInt(f2.getName().split("_")[0]);
            return Integer.compare(n1, n2);
        });

        try (PDDocument document = new PDDocument()) {

            for (File imageFile : imageFiles) {

                PDImageXObject image =
                        PDImageXObject.createFromFileByContent(imageFile, document);

                PDRectangle pageSize =
                        new PDRectangle(image.getWidth(), image.getHeight());

                PDPage page = new PDPage(pageSize);
                document.addPage(page);

                try (PDPageContentStream contentStream =
                             new PDPageContentStream(document, page)) {

                    contentStream.drawImage(
                            image,
                            0,
                            0,
                            pageSize.getWidth(),
                            pageSize.getHeight()
                    );
                }
            }

            document.save(outputPdf);
        }

        System.out.println("✔ PDF created:");
        System.out.println(outputPdf.getAbsolutePath());
    }
}
