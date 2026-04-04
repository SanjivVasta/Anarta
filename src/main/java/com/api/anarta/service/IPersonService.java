package com.api.anarta.service;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;
import com.api.anarta.dto.routine.RoutineDDTO;

import java.util.List;
import java.util.UUID;

public interface IPersonService {

    List<PersonDDTO> getAllPeople();

    PersonDDTO getPersonById(UUID id);

    PersonDDTO createPerson(PersonADTO personADTO);

    PersonDDTO updatePerson(UUID id, PersonADTO personADTO);

    List<RoutineDDTO> getRoutinesForPerson(UUID personId);

    PersonDDTO assignRoutineToPerson(UUID personId, UUID routineId);

    void deletePerson(UUID id);
}
