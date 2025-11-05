package org.userregistration.services;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.userregistration.dtos.ApplicantRequest;
import org.userregistration.dtos.ApplicantResponse;
import org.userregistration.entities.Applicant;
import org.userregistration.repositories.ApplicantRepository;

@Service
public class ApplicantServiceImpl implements ApplicantService {

    @Autowired
    private final ApplicantRepository applicantRepository;
    @Autowired
    private final BCryptPasswordEncoder passwordEncoder;

    public ApplicantServiceImpl(ApplicantRepository applicantRepository, BCryptPasswordEncoder passwordEncoder) {
        this.applicantRepository = applicantRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ApplicantResponse registerApplicant(ApplicantRequest request) {
        Applicant applicant = Applicant.builder()
                .firstName(request.getFirstName())
                .middleName(request.getMiddleName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .alternateMobile(request.getAlternateMobile())
                .sourceOfInformation(request.getSourceOfInformation())
                .lastYearIncome(request.getLastYearIncome())
                .currentOccupation(request.getCurrentOccupation())
                .state(request.getState())
                .district(request.getDistrict())
                .stretchDetails(request.getStretchDetails())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .frontage(request.getFrontage())
                .rearLength(request.getRearLength())
                .rhsDepth(request.getRhsDepth())
                .lhsDepth(request.getLhsDepth())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        Applicant saved = applicantRepository.save(applicant);

        // Map Entity → Response DTO (no password)
        return ApplicantResponse.builder()
                .id(saved.getId())
                .firstName(saved.getFirstName())
                .middleName(saved.getMiddleName())
                .lastName(saved.getLastName())
                .email(saved.getEmail())
                .mobile(saved.getMobile())
                .alternateMobile(saved.getAlternateMobile())
                .sourceOfInformation(saved.getSourceOfInformation())
                .lastYearIncome(saved.getLastYearIncome())
                .currentOccupation(saved.getCurrentOccupation())
                .state(saved.getState())
                .district(saved.getDistrict())
                .stretchDetails(saved.getStretchDetails())
                .latitude(saved.getLatitude())
                .longitude(saved.getLongitude())
                .frontage(saved.getFrontage())
                .rearLength(saved.getRearLength())
                .rhsDepth(saved.getRhsDepth())
                .lhsDepth(saved.getLhsDepth())
                .username(saved.getUsername())
                .build();

    }

}
