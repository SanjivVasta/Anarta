package com.api.anarta.controller;

import com.api.anarta.dto.sessionentry.SessionEntryADTO;
import com.api.anarta.dto.sessionentry.SessionEntryDDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/session-entry")
public interface ISessionEntryController {

    @GetMapping(produces = "application/json")
    ResponseEntity<List<SessionEntryDDTO>> getAllSessionEntries();

    @GetMapping(value = "/{id}", produces = "application/json")
    ResponseEntity<SessionEntryDDTO> getSessionEntryById(@PathVariable("id") UUID id);

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<SessionEntryDDTO> createSessionEntry(@Valid @RequestBody SessionEntryADTO sessionEntryADTO);

    @PutMapping(value = "/{id}", consumes = "application/json", produces = "application/json")
    ResponseEntity<SessionEntryDDTO> updateSessionEntry(@PathVariable("id") UUID id, @Valid @RequestBody SessionEntryADTO sessionEntryADTO);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteSessionEntry(@PathVariable("id") UUID id);
}

