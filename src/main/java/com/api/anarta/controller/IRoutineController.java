package com.api.anarta.controller;

import com.api.anarta.dto.routine.RoutineADTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.dto.session.SessionDDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/routine")
public interface IRoutineController {

    @GetMapping(produces = "application/json")
    ResponseEntity<List<RoutineDDTO>> getAllRoutines();

    @GetMapping(value = "/{id}", produces = "application/json")
    ResponseEntity<RoutineDDTO> getRoutineById(@PathVariable("id") UUID id);

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<RoutineDDTO> createRoutine(@Valid @RequestBody RoutineADTO routineADTO);

    @PutMapping(value = "/{id}", consumes = "application/json", produces = "application/json")
    ResponseEntity<RoutineDDTO> updateRoutine(@PathVariable("id") UUID id, @Valid @RequestBody RoutineADTO routineADTO);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteRoutine(@PathVariable("id") UUID id);

    @GetMapping(value = "/{id}/sessions", produces = "application/json")
    ResponseEntity<List<SessionDDTO>> getSessionsForRoutine(@PathVariable("id") UUID id);

    @PutMapping(value = "/{id}/sessions/{sessionId}", produces = "application/json")
    ResponseEntity<SessionDDTO> addSessionToRoutine(@PathVariable("id") UUID routineId, @PathVariable("sessionId") UUID sessionId);
}

