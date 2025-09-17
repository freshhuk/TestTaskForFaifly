package org.test.testtaskforfaifly.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.testtaskforfaifly.domain.entity.Visit;
import org.test.testtaskforfaifly.services.PatientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.test.testtaskforfaifly.domain.entity.Patient;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService){
        this.patientService = patientService;
    }

    @GetMapping("/getPatients")
    public ResponseEntity<Map<String, Object>> getPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) List<Long> doctorIds) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Patient> patients = patientService.getPatients(pageable, search, doctorIds);

        // Формуємо відповідь у потрібному форматі
        Map<String, Object> response = new HashMap<>();
        response.put("data", convertToPatientResponse(patients.getContent()));
        response.put("count", patients.getTotalElements());

        return ResponseEntity.ok(response);
    }

    // Метод для конвертації пацієнтів у відповідний формат
    private List<Map<String, Object>> convertToPatientResponse(List<Patient> patients) {
        List<Map<String, Object>> response = new ArrayList<>();
        for (Patient patient : patients) {
            Map<String, Object> patientData = new HashMap<>();
            patientData.put("firstName", patient.getFirstName());
            patientData.put("lastName", patient.getLastName());

            // Останні візити пацієнта
            List<Map<String, Object>> lastVisits = new ArrayList<>();
            for (Visit visit : patient.getVisits()) {
                Map<String, Object> visitData = new HashMap<>();
                visitData.put("start", visit.getStartDateTime().toString());
                visitData.put("end", visit.getEndDateTime().toString());

                // Інформація про лікаря
                Map<String, Object> doctorData = new HashMap<>();
                doctorData.put("firstName", visit.getDoctor().getFirstName());
                doctorData.put("lastName", visit.getDoctor().getLastName());
                doctorData.put("totalPatients", visit.getDoctor().getVisits().size());

                visitData.put("doctor", doctorData);
                lastVisits.add(visitData);
            }

            patientData.put("lastVisits", lastVisits);
            response.add(patientData);
        }
        return response;
    }
}

