package com.api.anarta.controller;

import com.api.anarta.dto.sessionentry.SessionEntryADTO;
import com.api.anarta.dto.sessionentry.SessionEntryDDTO;
import com.api.anarta.service.ISessionEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class SessionEntryController implements ISessionEntryController {

    private final ISessionEntryService sessionEntryService;

    @Override
    public ResponseEntity<List<SessionEntryDDTO>> getAllSessionEntries() {
        return ResponseEntity.ok(sessionEntryService.getAllSessionEntries());
    }

    @Override
    public ResponseEntity<SessionEntryDDTO> getSessionEntryById(UUID id) {
        return ResponseEntity.ok(sessionEntryService.getSessionEntryById(id));
    }

    @Override
    public ResponseEntity<SessionEntryDDTO> createSessionEntry(SessionEntryADTO sessionEntryADTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionEntryService.createSessionEntry(sessionEntryADTO));
    }

    @Override
    public ResponseEntity<SessionEntryDDTO> updateSessionEntry(UUID id, SessionEntryADTO sessionEntryADTO) {
        return ResponseEntity.ok(sessionEntryService.updateSessionEntry(id, sessionEntryADTO));
    }

    @Override
    public ResponseEntity<Void> deleteSessionEntry(UUID id) {
        sessionEntryService.deleteSessionEntry(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<SessionEntryDDTO>> getEntriesForSession(UUID sessionId) {
        return ResponseEntity.ok(sessionEntryService.getEntriesForSession(sessionId));
    }

    @Override
    public ResponseEntity<SessionEntryDDTO> addSessionEntryToSession(UUID sessionId, SessionEntryADTO sessionEntryADTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(sessionEntryService.addSessionEntryToSession(sessionId, sessionEntryADTO));
    }
}


