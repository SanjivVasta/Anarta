package com.api.anarta.controller;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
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
}

