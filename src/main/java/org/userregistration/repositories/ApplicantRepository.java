package org.userregistration.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.userregistration.entities.Applicant;

import java.util.Optional;

public interface ApplicantRepository extends JpaRepository<Applicant, String> {
    Optional<Applicant> findByUsername(String username);

}
