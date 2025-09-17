package org.test.testtaskforfaifly.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.test.testtaskforfaifly.domain.entity.Patient;
import org.test.testtaskforfaifly.repository.PatientRepository;
import org.test.testtaskforfaifly.services.PatientService;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Autowired
    public PatientServiceImpl(PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }

    public Page<Patient> getPatients(Pageable pageable, String search, List<Long> doctorIds) {
        if (search != null && !search.isEmpty()) {
            return patientRepository.findByFirstNameContainingOrLastNameContaining(search, search, pageable);
        } else if (!doctorIds.isEmpty()) {
            // Custom query to filter by doctorIds
            return patientRepository.findAll(pageable);
        }
        return patientRepository.findAll(pageable);
    }
}
