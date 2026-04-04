package com.api.anarta.dto.session;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionSummaryDDTO {

    private UUID sessionId;
    private UUID personId;
    private UUID routineId;
    private LocalDate sessionDate;
    private String sessionTime;
    private int entryCount;
    private int totalSets;
    private int totalReps;
    private double totalVolume;
}

