package org.test.testtaskforfaifly.services;

import java.time.LocalDateTime;

public interface VisitService {
    void createVisit(LocalDateTime start, LocalDateTime end, Long patientId, Long doctorId);

}
