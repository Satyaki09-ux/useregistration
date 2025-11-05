package org.userregistration.services;

import org.userregistration.dtos.ApplicantRequest;
import org.userregistration.dtos.ApplicantResponse;
import org.userregistration.entities.Applicant;

public interface ApplicantService {
    ApplicantResponse registerApplicant(ApplicantRequest request);
}
