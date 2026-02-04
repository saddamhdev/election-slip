package com.example.election.election.matching;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelVoterCenterReader {

    public static List<VoterAreaCenter> read(File excelFile) {

        List<VoterAreaCenter> list = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(excelFile);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {

                // ⛔ skip header row
                if (row.getRowNum() == 0) continue;

                Cell numberCell = row.getCell(0); // center number
                Cell centerCell = row.getCell(3); // center name
                Cell areaCell   = row.getCell(4); // voter area
                Cell typeCell   = row.getCell(6); // center type
                Cell thanaCell  = row.getCell(1); // thana
                Cell unionCell  = row.getCell(2); // union


                if (areaCell == null || centerCell == null || numberCell == null)
                    continue;

                String voterArea  = areaCell.getStringCellValue().trim();
                String centerName = centerCell.getStringCellValue().trim();

                String centerNumber;
                if (numberCell.getCellType() == CellType.NUMERIC) {
                    centerNumber = String.valueOf((int) numberCell.getNumericCellValue());
                } else {
                    centerNumber = numberCell.getStringCellValue().trim();
                }

                String centerType = (typeCell != null)
                        ? typeCell.getStringCellValue().trim()
                        : "";

                String thana = (thanaCell != null)
                        ? thanaCell.getStringCellValue().trim()
                        : "";

                String union = (unionCell != null)
                        ? unionCell.getStringCellValue().trim()
                        : "";

                if (voterArea.isEmpty() || centerName.isEmpty() || centerNumber.isEmpty())
                    continue;

                list.add(new VoterAreaCenter(
                        voterArea,
                        centerName,
                        centerNumber,
                        centerType,
                        thana,
                        union
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel", e);
        }

        return list;
    }
}
