package org.userregistration.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ApplicantRequest {
    @JsonProperty("first_name")
    private String firstName;
    @JsonProperty("middle_name")
    private String middleName;
    @JsonProperty("last_name")
    private String lastName;
    @JsonProperty("email")
    private String email;
    @JsonProperty("mobile")
    private String mobile;
    @JsonProperty("alternate_mobile")
    private String alternateMobile;
    @JsonProperty("source_of_information")
    private String sourceOfInformation;
    @JsonProperty("last_year_income")
    private double lastYearIncome;
    @JsonProperty("current_occupation")
    private String currentOccupation;
    @JsonProperty("state")
    private String state;
    @JsonProperty("district")
    private String district;
    @JsonProperty("stretch_details")
    private String stretchDetails;
    @JsonProperty("latitude")
    private double latitude;
    @JsonProperty("longitude")
    private double longitude;
    @JsonProperty("frontage")
    private double frontage;
    @JsonProperty("rear_length")
    private double rearLength;
    @JsonProperty("rhs_depth")
    private double rhsDepth;
    @JsonProperty("lhs_depth")
    private double lhsDepth;
    @JsonProperty("username")
    private String username;
    @JsonProperty("password")
    private String password;
}
