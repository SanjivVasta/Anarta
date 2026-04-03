package com.api.anarta.controller;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.service.ISessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class SessionController implements ISessionController {

    private final ISessionService sessionService;

    @Override
    public ResponseEntity<List<SessionDDTO>> getAllSessions() {
        return ResponseEntity.ok(sessionService.getAllSessions());
    }

    @Override
    public ResponseEntity<SessionDDTO> getSessionById(UUID id) {
        return ResponseEntity.ok(sessionService.getSessionById(id));
    }

    @Override
    public ResponseEntity<SessionDDTO> createSession(SessionADTO sessionADTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionService.createSession(sessionADTO));
    }

    @Override
    public ResponseEntity<SessionDDTO> updateSession(UUID id, SessionADTO sessionADTO) {
        return ResponseEntity.ok(sessionService.updateSession(id, sessionADTO));
    }

    @Override
    public ResponseEntity<Void> deleteSession(UUID id) {
        sessionService.deleteSession(id);
        return ResponseEntity.noContent().build();
    }
}


