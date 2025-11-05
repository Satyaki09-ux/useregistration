package org.userregistration.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity(name = "applicant")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Applicant {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    @Column(name = "id", length = 36)
    private String id;
    // Applicant Details
    @JsonProperty("first_name")
    @Column(length = 100)
    private String firstName;
    @JsonProperty("middle_name")
    @Column(length = 100)
    private String middleName;
    @JsonProperty("last_name")
    @Column(length = 100)
    private String lastName;
    @JsonProperty("email")
    @Column(length = 100)
    private String email;
    @JsonProperty("mobile")
    @Column(length = 25)
    private String mobile;
    @JsonProperty("alternate_mobile")
    @Column(length = 25)
    private String alternateMobile;
    @JsonProperty("source_of_information")
    private String sourceOfInformation;
    @JsonProperty("last_year_income")
    private double lastYearIncome;
    @JsonProperty("current_occupation")
    @Column(length = 100)
    private String currentOccupation;

    // Proposed Location Details
    @JsonProperty("state")
    @Column(length = 100)
    private String state;
    @JsonProperty("district")
    @Column(length = 100)
    private String district;
    @JsonProperty("stretch_details")
    @Column(length = 100)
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

    // Authentication
    @JsonProperty("username")
    @Column(length = 100)
    private String username;
    @JsonProperty("password")
    @Column(length = 100)
    private String password;
}
