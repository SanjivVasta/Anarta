package com.api.anarta.service;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;

import java.util.List;
import java.util.UUID;

public interface ISessionService {

    List<SessionDDTO> getAllSessions();

    SessionDDTO getSessionById(UUID id);

    SessionDDTO createSession(SessionADTO dto);

    SessionDDTO updateSession(UUID id, SessionADTO dto);

    void deleteSession(UUID id);
}

