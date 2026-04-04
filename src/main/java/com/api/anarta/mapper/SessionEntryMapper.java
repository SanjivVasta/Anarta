package com.api.anarta.mapper;

import com.api.anarta.dto.sessionentry.SessionEntryADTO;
import com.api.anarta.dto.sessionentry.SessionEntryDDTO;
import com.api.anarta.model.sessionentry.SessionEntry;
import lombok.experimental.UtilityClass;

@UtilityClass
public class SessionEntryMapper {

    public SessionEntry toModel(SessionEntryADTO dto) {
        SessionEntry entry = new SessionEntry();
        entry.setSessionId(dto.getSessionId());
        entry.setExerciseName(dto.getExerciseName());
        entry.setWeight(dto.getWeight());
        entry.setReps(dto.getReps());
        entry.setSets(dto.getSets());
        entry.setNotes(dto.getNotes());
        return entry;
    }

    public SessionEntryDDTO toDisplayDto(SessionEntry entry) {
        return new SessionEntryDDTO(
            entry.getId(),
            entry.getSessionId(),
            entry.getExerciseName(),
            entry.getWeight(),
            entry.getReps(),
            entry.getSets(),
            entry.getNotes()
        );
    }

    public SessionEntry merge(SessionEntry existing, SessionEntryADTO dto) {
        SessionEntry entry = new SessionEntry();
        entry.setId(existing.getId());
        entry.setSessionId(dto.getSessionId());
        entry.setExerciseName(dto.getExerciseName());
        entry.setWeight(dto.getWeight());
        entry.setReps(dto.getReps());
        entry.setSets(dto.getSets());
        entry.setNotes(dto.getNotes());
        return entry;
    }
}

