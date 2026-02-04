package com.example.election.election.matching;
public class VoterAreaCenter {

    private final String voterArea;
    private final String centerName;
    private final String centerNumber;
    private final String centerType;
    private String thana;
    private String union;
    private String cityCorporation;
    public VoterAreaCenter(String voterArea, String centerName, String centerNumber, String centerType, String thana,  String union) {
        this.voterArea = voterArea;
        this.centerName = centerName;
        this.centerNumber = centerNumber;
        this.centerType = centerType;
        this.thana = thana;
        this.union = union;
    }

    public String getVoterArea() {
        return voterArea;
    }

    public String getCenterName() {
        return centerName;
    }
    public String getCenterNumber() {
        return centerNumber;
    }
    public String getCenterType() {
        return centerType;
    }
    public String getThana() {
        return thana;
    }
    public String getUnion() {
        return union;
    }

    public String getCityCorporation() {
        return cityCorporation;
    }

    public void setCityCorporation(String cityCorporation) {
        this.cityCorporation = cityCorporation;
    }

    @Override
    public String toString() {
        return "VoterAreaCenter{" +
                "voterArea='" + voterArea + '\'' +
                ", centerName='" + centerName + '\'' +
                ", centerNumber='" + centerNumber + '\'' +
                ", centerType='" + centerType + '\'' +
                ", thana='" + thana + '\'' +
                ", union='" + union + '\'' +
                '}';
    }
}
