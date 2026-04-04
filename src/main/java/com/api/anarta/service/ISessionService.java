package com.api.anarta.service;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.dto.session.SessionSummaryDDTO;

import java.util.List;
import java.util.UUID;

public interface ISessionService {

    List<SessionDDTO> getAllSessions();

    List<SessionDDTO> getSessionsForPerson(UUID personId);

    List<SessionDDTO> getSessionsForRoutine(UUID routineId);

    SessionDDTO getSessionById(UUID id);

    SessionDDTO createSession(SessionADTO dto);

    SessionDDTO updateSession(UUID id, SessionADTO dto);

    void deleteSession(UUID id);

    SessionDDTO addSessionToRoutine(UUID sessionId, UUID routineId);

    SessionDDTO removeRoutineFromSession(UUID sessionId);

    SessionSummaryDDTO getSessionSummary(UUID sessionId);

    SessionSummaryDDTO getLatestSessionSummaryForPerson(UUID personId);
}

