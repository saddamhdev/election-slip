package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import java.time.OffsetDateTime;
import io.swagger.v3.oas.annotations.media.Schema;


import javax.annotation.processing.Generated;
import java.util.*;

/**
 * FirstPageResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-01-31T11:19:08.497730200+06:00[Asia/Dhaka]", comments = "Generator version: 7.19.0")
public class FirstPageResponse {

  private String country;

  private String authority;

  private String listType;

  /**
   * Gets or Sets gender
   */
  public enum GenderEnum {
    u("পুরুষ"),
    
    u2("মহিলা"),
    
    u3("অন্যান্য");

    private final String value;

    GenderEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static GenderEnum fromValue(String value) {
      for (GenderEnum b : GenderEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private GenderEnum gender;

  private String district;

  private String upazila;

  private String municipality;

  private String wardNo;

  private String voterArea;

  private String voterAreaCode;

  private Integer totalVoters;

  private Integer totalMaleVoters;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate publicationDate;

  public FirstPageResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public FirstPageResponse(String country, String authority, String listType, GenderEnum gender, String district, String upazila, String municipality, String wardNo, String voterArea, String voterAreaCode, Integer totalVoters, Integer totalMaleVoters, LocalDate publicationDate) {
    this.country = country;
    this.authority = authority;
    this.listType = listType;
    this.gender = gender;
    this.district = district;
    this.upazila = upazila;
    this.municipality = municipality;
    this.wardNo = wardNo;
    this.voterArea = voterArea;
    this.voterAreaCode = voterAreaCode;
    this.totalVoters = totalVoters;
    this.totalMaleVoters = totalMaleVoters;
    this.publicationDate = publicationDate;
  }

  public FirstPageResponse country(String country) {
    this.country = country;
    return this;
  }

  /**
   * Get country
   * @return country
   */
  @NotNull
  @Schema(name = "country", example = "বাংলাদেশ", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("country")
  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public FirstPageResponse authority(String authority) {
    this.authority = authority;
    return this;
  }

  /**
   * Get authority
   * @return authority
   */
  @NotNull 
  @Schema(name = "authority", example = "নির্বাচন কমিশন", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("authority")
  public String getAuthority() {
    return authority;
  }

  public void setAuthority(String authority) {
    this.authority = authority;
  }

  public FirstPageResponse listType(String listType) {
    this.listType = listType;
    return this;
  }

  /**
   * Get listType
   * @return listType
   */
  @NotNull 
  @Schema(name = "listType", example = "ভোটার তালিকা", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("listType")
  public String getListType() {
    return listType;
  }

  public void setListType(String listType) {
    this.listType = listType;
  }

  public FirstPageResponse gender(GenderEnum gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Get gender
   * @return gender
   */
  @NotNull 
  @Schema(name = "gender", example = "পুরুষ", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("gender")
  public GenderEnum getGender() {
    return gender;
  }

  public void setGender(GenderEnum gender) {
    this.gender = gender;
  }

  public FirstPageResponse district(String district) {
    this.district = district;
    return this;
  }

  /**
   * Get district
   * @return district
   */
  @NotNull 
  @Schema(name = "district", example = "জয়পুরহাট", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("district")
  public String getDistrict() {
    return district;
  }

  public void setDistrict(String district) {
    this.district = district;
  }

  public FirstPageResponse upazila(String upazila) {
    this.upazila = upazila;
    return this;
  }

  /**
   * Get upazila
   * @return upazila
   */
  @NotNull 
  @Schema(name = "upazila", example = "জয়পুরহাট সদর", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("upazila")
  public String getUpazila() {
    return upazila;
  }

  public void setUpazila(String upazila) {
    this.upazila = upazila;
  }

  public FirstPageResponse municipality(String municipality) {
    this.municipality = municipality;
    return this;
  }

  /**
   * Get municipality
   * @return municipality
   */
  @NotNull 
  @Schema(name = "municipality", example = "জয়পুরহাট পৌরসভা", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("municipality")
  public String getMunicipality() {
    return municipality;
  }

  public void setMunicipality(String municipality) {
    this.municipality = municipality;
  }

  public FirstPageResponse wardNo(String wardNo) {
    this.wardNo = wardNo;
    return this;
  }

  /**
   * Get wardNo
   * @return wardNo
   */
  @NotNull 
  @Schema(name = "wardNo", example = "02", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("wardNo")
  public String getWardNo() {
    return wardNo;
  }

  public void setWardNo(String wardNo) {
    this.wardNo = wardNo;
  }

  public FirstPageResponse voterArea(String voterArea) {
    this.voterArea = voterArea;
    return this;
  }

  /**
   * Get voterArea
   * @return voterArea
   */
  @NotNull 
  @Schema(name = "voterArea", example = "খঞ্জনপুর উত্তরপাড়া", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("voterArea")
  public String getVoterArea() {
    return voterArea;
  }

  public void setVoterArea(String voterArea) {
    this.voterArea = voterArea;
  }

  public FirstPageResponse voterAreaCode(String voterAreaCode) {
    this.voterAreaCode = voterAreaCode;
    return this;
  }

  /**
   * Get voterAreaCode
   * @return voterAreaCode
   */
  @NotNull 
  @Schema(name = "voterAreaCode", example = "0008", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("voterAreaCode")
  public String getVoterAreaCode() {
    return voterAreaCode;
  }

  public void setVoterAreaCode(String voterAreaCode) {
    this.voterAreaCode = voterAreaCode;
  }

  public FirstPageResponse totalVoters(Integer totalVoters) {
    this.totalVoters = totalVoters;
    return this;
  }

  /**
   * Get totalVoters
   * @return totalVoters
   */
  @NotNull 
  @Schema(name = "totalVoters", example = "780", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("totalVoters")
  public Integer getTotalVoters() {
    return totalVoters;
  }

  public void setTotalVoters(Integer totalVoters) {
    this.totalVoters = totalVoters;
  }

  public FirstPageResponse totalMaleVoters(Integer totalMaleVoters) {
    this.totalMaleVoters = totalMaleVoters;
    return this;
  }

  /**
   * Get totalMaleVoters
   * @return totalMaleVoters
   */
  @NotNull 
  @Schema(name = "totalMaleVoters", example = "382", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("totalMaleVoters")
  public Integer getTotalMaleVoters() {
    return totalMaleVoters;
  }

  public void setTotalMaleVoters(Integer totalMaleVoters) {
    this.totalMaleVoters = totalMaleVoters;
  }

  public FirstPageResponse publicationDate(LocalDate publicationDate) {
    this.publicationDate = publicationDate;
    return this;
  }

  /**
   * Get publicationDate
   * @return publicationDate
   */
  @NotNull @Valid
  @Schema(name = "publicationDate", example = "2025-11-24", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("publicationDate")
  public LocalDate getPublicationDate() {
    return publicationDate;
  }

  public void setPublicationDate(LocalDate publicationDate) {
    this.publicationDate = publicationDate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FirstPageResponse firstPageResponse = (FirstPageResponse) o;
    return Objects.equals(this.country, firstPageResponse.country) &&
        Objects.equals(this.authority, firstPageResponse.authority) &&
        Objects.equals(this.listType, firstPageResponse.listType) &&
        Objects.equals(this.gender, firstPageResponse.gender) &&
        Objects.equals(this.district, firstPageResponse.district) &&
        Objects.equals(this.upazila, firstPageResponse.upazila) &&
        Objects.equals(this.municipality, firstPageResponse.municipality) &&
        Objects.equals(this.wardNo, firstPageResponse.wardNo) &&
        Objects.equals(this.voterArea, firstPageResponse.voterArea) &&
        Objects.equals(this.voterAreaCode, firstPageResponse.voterAreaCode) &&
        Objects.equals(this.totalVoters, firstPageResponse.totalVoters) &&
        Objects.equals(this.totalMaleVoters, firstPageResponse.totalMaleVoters) &&
        Objects.equals(this.publicationDate, firstPageResponse.publicationDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(country, authority, listType, gender, district, upazila, municipality, wardNo, voterArea, voterAreaCode, totalVoters, totalMaleVoters, publicationDate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FirstPageResponse {\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    authority: ").append(toIndentedString(authority)).append("\n");
    sb.append("    listType: ").append(toIndentedString(listType)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    district: ").append(toIndentedString(district)).append("\n");
    sb.append("    upazila: ").append(toIndentedString(upazila)).append("\n");
    sb.append("    municipality: ").append(toIndentedString(municipality)).append("\n");
    sb.append("    wardNo: ").append(toIndentedString(wardNo)).append("\n");
    sb.append("    voterArea: ").append(toIndentedString(voterArea)).append("\n");
    sb.append("    voterAreaCode: ").append(toIndentedString(voterAreaCode)).append("\n");
    sb.append("    totalVoters: ").append(toIndentedString(totalVoters)).append("\n");
    sb.append("    totalMaleVoters: ").append(toIndentedString(totalMaleVoters)).append("\n");
    sb.append("    publicationDate: ").append(toIndentedString(publicationDate)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

