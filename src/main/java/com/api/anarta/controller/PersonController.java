package com.api.anarta.controller;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.service.IPersonService;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.dto.session.SessionSummaryDDTO;
import com.api.anarta.service.ISessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PersonController implements IPersonController {

    private final IPersonService personService;
    private final ISessionService sessionService;

    @Override
    public ResponseEntity<List<PersonDDTO>> getAllPeople() {
        return ResponseEntity.ok(personService.getAllPeople());
    }

    @Override
    public ResponseEntity<PersonDDTO> getPersonById(UUID id) {
        return ResponseEntity.ok(personService.getPersonById(id));
    }

    @Override
    public ResponseEntity<PersonDDTO> createPerson(PersonADTO personADTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personService.createPerson(personADTO));
    }

    @Override
    public ResponseEntity<PersonDDTO> updatePerson(UUID id, PersonADTO personADTO) {
        return ResponseEntity.ok(personService.updatePerson(id, personADTO));
    }

    @Override
    public ResponseEntity<Void> deletePerson(UUID id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<SessionDDTO>> getSessionsForPerson(UUID id) {
        return ResponseEntity.ok(sessionService.getSessionsForPerson(id));
    }

    @Override
    public ResponseEntity<List<RoutineDDTO>> getRoutinesForPerson(UUID id) {
        return ResponseEntity.ok(personService.getRoutinesForPerson(id));
    }

    @Override
    public ResponseEntity<PersonDDTO> assignRoutineToPerson(UUID id, UUID routineId) {
        return ResponseEntity.ok(personService.assignRoutineToPerson(id, routineId));
    }

    @Override
    public ResponseEntity<SessionSummaryDDTO> getLatestSessionSummaryForPerson(UUID id) {
        return ResponseEntity.ok(sessionService.getLatestSessionSummaryForPerson(id));
    }
}


