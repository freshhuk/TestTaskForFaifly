package org.test.testtaskforfaifly.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.testtaskforfaifly.services.VisitService;
import org.springframework.web.bind.annotation.RequestBody;
import org.test.testtaskforfaifly.domain.dto.VisitRequest;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/visits")
public class VisitController {


    private final VisitService visitService;

    @Autowired
    public VisitController(VisitService visitService){
        this.visitService = visitService;
    }

    @PostMapping("/createVisit")
    public ResponseEntity<String> createVisit(@RequestBody VisitRequest visitRequest) {
        LocalDateTime start = LocalDateTime.parse(visitRequest.getStart());
        LocalDateTime end = LocalDateTime.parse(visitRequest.getEnd());
        visitService.createVisit(start, end, visitRequest.getPatientId(), visitRequest.getDoctorId());
        return ResponseEntity.ok("Visit created successfully");
    }
}

