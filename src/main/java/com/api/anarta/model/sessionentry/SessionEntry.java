package com.api.anarta.model.sessionentry;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class SessionEntry {

    private UUID id;
    private UUID sessionId;
    private String exerciseName;
    private Float weight;
    private Integer reps;
    private Integer sets;
    private String notes;
}