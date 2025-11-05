package org.userregistration.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.userregistration.dtos.ApplicantRequest;
import org.userregistration.dtos.ApplicantResponse;
import org.userregistration.entities.Applicant;
import org.userregistration.services.ApplicantService;

@RestController
@RequestMapping("/ifuel")
public class ApplicantController {
    @Autowired
    private final ApplicantService applicantService;

    public ApplicantController(ApplicantService applicantService) {
        this.applicantService = applicantService;
    }

    @PostMapping("/register")
    public ApplicantResponse register(@RequestBody ApplicantRequest request) {
        return applicantService.registerApplicant(request);
    }
}
