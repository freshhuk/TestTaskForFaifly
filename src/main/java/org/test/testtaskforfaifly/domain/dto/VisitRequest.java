package org.test.testtaskforfaifly.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VisitRequest {
    private String start;
    private String end;
    private Long patientId;
    private Long doctorId;
}
