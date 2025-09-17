package org.test.testtaskforfaifly.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.test.testtaskforfaifly.domain.entity.Patient;

import java.util.List;

public interface PatientService {
    Page<Patient> getPatients(Pageable pageable, String search, List<Long> doctorIds);
}
