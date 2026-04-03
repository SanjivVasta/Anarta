package com.api.anarta.service;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;

import java.util.List;
import java.util.UUID;

public interface IPersonService {

    List<PersonDDTO> getAllPeople();

    PersonDDTO getPersonById(UUID id);

    PersonDDTO createPerson(PersonADTO personADTO);

    PersonDDTO updatePerson(UUID id, PersonADTO personADTO);

    void deletePerson(UUID id);
}
