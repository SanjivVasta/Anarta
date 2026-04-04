package com.api.anarta.controller;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.dto.session.SessionSummaryDDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/person")
public interface IPersonController {

    @GetMapping(produces = "application/json")
    ResponseEntity<List<PersonDDTO>> getAllPeople();

    @GetMapping(value = "/{id}", produces = "application/json")
    ResponseEntity<PersonDDTO> getPersonById(@PathVariable("id") UUID id);

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<PersonDDTO> createPerson(@Valid @RequestBody PersonADTO personADTO);

    @PutMapping(value = "/{id}", consumes = "application/json", produces = "application/json")
    ResponseEntity<PersonDDTO> updatePerson(
            @PathVariable("id") UUID id,
            @Valid @RequestBody PersonADTO personADTO
    );

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deletePerson(@PathVariable("id") UUID id);

    @GetMapping(value = "/{id}/sessions", produces = "application/json")
    ResponseEntity<List<SessionDDTO>> getSessionsForPerson(@PathVariable("id") UUID id);

    @GetMapping(value = "/{id}/routines", produces = "application/json")
    ResponseEntity<List<RoutineDDTO>> getRoutinesForPerson(@PathVariable("id") UUID id);

    @PostMapping(value = "/{id}/routines/{routineId}", produces = "application/json")
    ResponseEntity<PersonDDTO> assignRoutineToPerson(@PathVariable("id") UUID id, @PathVariable("routineId") UUID routineId);

    @GetMapping(value = "/{id}/sessions/latest", produces = "application/json")
    ResponseEntity<SessionSummaryDDTO> getLatestSessionSummaryForPerson(@PathVariable("id") UUID id);
}
