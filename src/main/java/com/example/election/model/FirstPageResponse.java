package com.example.election.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FirstPageResponse {
    private String country;
    private String authority;
    private String listType;
    private String gender;
    private String district;
    private String upazila;
    private String municipality;
    private String wardNo;
    private String voterArea;
    private String voterAreaCode;
    private Integer totalVoters;
    private Integer totalMaleVoters;
    private LocalDate publicationDate;
}
