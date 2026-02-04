package com.example.election.election;
public class VoterPdfMeta {

    private String district;
    private String thana;
    private String cityCorporation;
    private String union;
    private String voterType;   // মহিলা / পুরুষ
    private String voterArea;   // আমদই
    private String centerNumber;  // কেন্দ্রের নাম
    private String totalVoter;
    private String femaleVoter;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getThana() {
        return thana;
    }

    public void setThana(String thana) {
        this.thana = thana;
    }

    public String getCityCorporation() {
        return cityCorporation;
    }

    public void setCityCorporation(String cityCorporation) {
        this.cityCorporation = cityCorporation;
    }

    public String getUnion() {
        return union;
    }

    public void setUnion(String union) {
        this.union = union;
    }

    public String getVoterArea() {
        return voterArea;
    }

    public void setVoterArea(String voterArea) {
        this.voterArea = voterArea;
    }

    public String getTotalVoter() {
        return totalVoter;
    }

    public void setTotalVoter(String totalVoter) {
        this.totalVoter = totalVoter;
    }

    public String getFemaleVoter() {
        return femaleVoter;
    }

    public void setFemaleVoter(String femaleVoter) {
        this.femaleVoter = femaleVoter;
    }

    public String getVoterType() {
        return voterType;
    }

    public void setVoterType(String voterType) {
        this.voterType = voterType;
    }

    public String getCenterNumber() {
        return centerNumber;
    }

    public void setCenterNumber(String centerNumber) {
        this.centerNumber = centerNumber;
    }

    @Override
    public String toString() {
        return "VoterPdfMeta{" +
                "district='" + district + '\'' +
                ", thana='" + thana + '\'' +
                ", cityCorporation='" + cityCorporation + '\'' +
                ", union='" + union + '\'' +
                ", voterType='" + voterType + '\'' +
                ", voterArea='" + voterArea + '\'' +
                ", centerNumber='" + centerNumber + '\'' +
                ", totalVoter='" + totalVoter + '\'' +
                ", femaleVoter='" + femaleVoter + '\'' +
                '}';
    }

    public boolean isComplete() {
        return district != null &&
                thana != null &&
                voterArea != null &&
                totalVoter != null &&
                femaleVoter != null;
    }

}
