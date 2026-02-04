package com.example.election.election.matching;
import java.io.File;
import java.util.List;

public class Test {

    public static void main(String[] args) {

        File excelFile = new File(
                "C:\\Users\\01957\\Downloads\\ভোট কেন্দ্রের তালিকা.xlsx"
        );

        // 🔹 Read from Excel
        List<VoterAreaCenter> list =
                ExcelVoterCenterReader.read(excelFile);

        String input = "বুলুপাড়ার দক্ষিণ অংশ";

        VoterAreaCenter centerInfo =
                VoterCenterFinder.findCenter(
                        input,
                        list
                );

        if (centerInfo == null) {
            throw new RuntimeException(
                    "No center found for area: " + input
            );
        }

        String centerName   = centerInfo.getCenterName();
        String centerNumber = centerInfo.getCenterNumber();
        System.out.println(centerName + " " + centerNumber);
    }
}
