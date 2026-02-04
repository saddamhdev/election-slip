package com.example.election.utility;

import java.io.*;
import java.util.zip.*;

public class ZipUtil {

    public static void unzip(File zipFile, File targetDir) throws IOException {
        targetDir.mkdirs();

        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {
                File newFile = new File(targetDir, entry.getName());

                if (entry.isDirectory()) {
                    newFile.mkdirs();
                    continue;
                }

                newFile.getParentFile().mkdirs();

                try (FileOutputStream fos = new FileOutputStream(newFile)) {
                    zis.transferTo(fos);
                }
            }
        }
    }

    public static File zipDirectory(File sourceDir, File zipFile) throws IOException {

        try (ZipOutputStream zos =
                     new ZipOutputStream(new FileOutputStream(zipFile))) {

            zipRecursive(sourceDir, sourceDir.getName(), zos);
        }

        return zipFile;
    }

    private static void zipRecursive(File file, String name, ZipOutputStream zos)
            throws IOException {

        if (file.isDirectory()) {
            for (File child : file.listFiles()) {
                zipRecursive(child, name + "/" + child.getName(), zos);
            }
            return;
        }

        zos.putNextEntry(new ZipEntry(name));

        try (FileInputStream fis = new FileInputStream(file)) {
            fis.transferTo(zos);
        }

        zos.closeEntry();
    }
}
