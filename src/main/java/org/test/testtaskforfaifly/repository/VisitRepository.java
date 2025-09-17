package org.test.testtaskforfaifly.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.testtaskforfaifly.domain.entity.Doctor;
import org.test.testtaskforfaifly.domain.entity.Visit;

import java.time.LocalDateTime;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {
    boolean existsByDoctorAndStartDateTimeLessThanEqualAndEndDateTimeGreaterThanEqual(Doctor doctor, LocalDateTime start, LocalDateTime end);
}