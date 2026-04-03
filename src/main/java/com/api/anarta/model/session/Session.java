package com.api.anarta.model.session;

import com.api.anarta.model.sessionentry.SessionEntry;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Session {

    private UUID id;
    private UUID personId;
    private UUID routineId;
    private UUID gymId;
    private LocalDate sessionDate;
    private String sessionTime;
    private List<SessionEntry> entries;
}