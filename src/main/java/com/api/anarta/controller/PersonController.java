package com.api.anarta.controller;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;
import com.api.anarta.service.IPersonService;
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
}


