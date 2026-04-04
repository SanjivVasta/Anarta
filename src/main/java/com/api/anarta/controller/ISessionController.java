package com.api.anarta.controller;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.dto.session.SessionSummaryDDTO;
import com.api.anarta.dto.sessionentry.SessionEntryADTO;
import com.api.anarta.dto.sessionentry.SessionEntryDDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/session")
public interface ISessionController {

    @GetMapping(produces = "application/json")
    ResponseEntity<List<SessionDDTO>> getAllSessions();

    @GetMapping(value = "/{id}", produces = "application/json")
    ResponseEntity<SessionDDTO> getSessionById(@PathVariable("id") UUID id);

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<SessionDDTO> createSession(@Valid @RequestBody SessionADTO sessionADTO);

    @PutMapping(value = "/{id}", consumes = "application/json", produces = "application/json")
    ResponseEntity<SessionDDTO> updateSession(@PathVariable("id") UUID id, @Valid @RequestBody SessionADTO sessionADTO);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteSession(@PathVariable("id") UUID id);

    @PutMapping(value = "/{sessionId}/routine/{routineId}", produces = "application/json")
    ResponseEntity<SessionDDTO> addSessionToRoutine(@PathVariable("sessionId") UUID sessionId, @PathVariable("routineId") UUID routineId);

    @DeleteMapping(value = "/{sessionId}/routine", produces = "application/json")
    ResponseEntity<SessionDDTO> removeRoutineFromSession(@PathVariable("sessionId") UUID sessionId);

    @GetMapping(value = "/{sessionId}/summary", produces = "application/json")
    ResponseEntity<SessionSummaryDDTO> getSessionSummary(@PathVariable("sessionId") UUID sessionId);

    @GetMapping(value = "/{sessionId}/entries", produces = "application/json")
    ResponseEntity<List<SessionEntryDDTO>> getEntriesForSession(@PathVariable("sessionId") UUID sessionId);

    @PostMapping(value = "/{sessionId}/entries", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<SessionEntryDDTO> addSessionEntryToSession(@PathVariable("sessionId") UUID sessionId, @Valid @RequestBody SessionEntryADTO sessionEntryADTO);
}

