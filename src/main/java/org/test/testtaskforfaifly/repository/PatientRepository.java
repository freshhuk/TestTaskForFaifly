package org.test.testtaskforfaifly.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.testtaskforfaifly.domain.entity.Patient;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    Page<Patient> findByFirstNameContainingOrLastNameContaining(String firstName, String lastName, Pageable pageable);
}
