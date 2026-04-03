package com.api.anarta.mapper;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.model.session.Session;
import lombok.experimental.UtilityClass;

@UtilityClass
public class SessionMapper {

    public Session toModel(SessionADTO dto) {
        Session session = new Session();
        session.setPersonId(dto.getPersonId());
        session.setRoutineId(dto.getRoutineId());
        session.setGymId(dto.getGymId());
        session.setSessionDate(dto.getSessionDate());
        session.setSessionTime(dto.getSessionTime());
        return session;
    }

    public SessionDDTO toDisplayDto(Session session) {
        return new SessionDDTO(
            session.getId(),
            session.getPersonId(),
            session.getRoutineId(),
            session.getGymId(),
            session.getSessionDate(),
            session.getSessionTime()
        );
    }

    public Session merge(Session existing, SessionADTO dto) {
        Session session = new Session();
        session.setId(existing.getId());
        session.setPersonId(dto.getPersonId());
        session.setRoutineId(dto.getRoutineId());
        session.setGymId(dto.getGymId());
        session.setSessionDate(dto.getSessionDate());
        session.setSessionTime(dto.getSessionTime());
        return session;
    }
}

