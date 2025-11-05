package org.userregistration.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApplicantResponse {
    private String id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String mobile;
    private String alternateMobile;
    private String sourceOfInformation;
    private double lastYearIncome;
    private String currentOccupation;
    private String state;
    private String district;
    private String stretchDetails;
    private Double latitude;
    private Double longitude;
    private double frontage;
    private double rearLength;
    private double rhsDepth;
    private double lhsDepth;
    private String username;
}

