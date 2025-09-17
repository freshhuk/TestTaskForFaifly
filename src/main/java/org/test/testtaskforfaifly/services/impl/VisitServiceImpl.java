package org.test.testtaskforfaifly.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.test.testtaskforfaifly.domain.entity.Doctor;
import org.test.testtaskforfaifly.domain.entity.Patient;
import org.test.testtaskforfaifly.domain.entity.Visit;
import org.test.testtaskforfaifly.repository.DoctorRepository;
import org.test.testtaskforfaifly.repository.PatientRepository;
import org.test.testtaskforfaifly.repository.VisitRepository;
import org.test.testtaskforfaifly.services.VisitService;

import java.time.LocalDateTime;

@Service
public class VisitServiceImpl implements VisitService {

    private final VisitRepository visitRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Autowired
    public VisitServiceImpl(VisitRepository visitRepository,DoctorRepository doctorRepository, PatientRepository patientRepository){
        this.visitRepository = visitRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public void createVisit(LocalDateTime start, LocalDateTime end, Long patientId, Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));

        boolean visitExists = visitRepository.existsByDoctorAndStartDateTimeLessThanEqualAndEndDateTimeGreaterThanEqual(doctor, start, end);
        if (visitExists) {
            throw new RuntimeException("Doctor is already booked at this time");
        }

        Visit visit = new Visit();
        visit.setStartDateTime(start);
        visit.setEndDateTime(end);
        visit.setPatient(patient);
        visit.setDoctor(doctor);
        visitRepository.save(visit);
    }
}

