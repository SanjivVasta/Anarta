package com.api.anarta.service;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.exception.NotFoundException;
import com.api.anarta.mapper.PersonMapper;
import com.api.anarta.mapper.RoutineMapper;
import com.api.anarta.model.person.Person;
import com.api.anarta.model.routine.Routine;
import com.api.anarta.repository.IPersonRepository;
import com.api.anarta.repository.IRoutineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PersonService implements IPersonService {

    private final IPersonRepository personRepository;
    private final IRoutineRepository routineRepository;

    @Override
    public List<PersonDDTO> getAllPeople() {
        return personRepository.findAll().stream()
            .map(PersonMapper::toDisplayDto)
            .toList();
    }

    @Override
    public PersonDDTO getPersonById(UUID id) {
        Person person = personRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Person", id));
        return PersonMapper.toDisplayDto(person);
    }

    @Override
    public PersonDDTO createPerson(PersonADTO personADTO) {
        Person person = PersonMapper.toModel(personADTO);
        Person savedPerson = personRepository.save(person);
        return PersonMapper.toDisplayDto(savedPerson);
    }

    @Override
    public PersonDDTO updatePerson(UUID id, PersonADTO personADTO) {
        Person existing = personRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Person", id));

        Person updated = PersonMapper.merge(existing, personADTO);
        updated.setId(id);
        Person saved = personRepository.save(updated);
        return PersonMapper.toDisplayDto(saved);
    }

    @Override
    public List<RoutineDDTO> getRoutinesForPerson(UUID personId) {
        Person person = personRepository.findById(personId)
            .orElseThrow(() -> new NotFoundException("Person", personId));

        if (person.getRoutineId() == null) {
            return List.of();
        }

        Routine routine = routineRepository.findById(person.getRoutineId())
            .orElseThrow(() -> new NotFoundException("Routine", person.getRoutineId()));
        return List.of(RoutineMapper.toDisplayDto(routine));
    }

    @Override
    public PersonDDTO assignRoutineToPerson(UUID personId, UUID routineId) {
        Person person = personRepository.findById(personId)
            .orElseThrow(() -> new NotFoundException("Person", personId));

        if (!routineRepository.existsById(routineId)) {
            throw new NotFoundException("Routine", routineId);
        }

        person.setRoutineId(routineId);
        Person saved = personRepository.save(person);
        return PersonMapper.toDisplayDto(saved);
    }

    @Override
    public void deletePerson(UUID id) {
        if (!personRepository.existsById(id)) {
            throw new NotFoundException("Person", id);
        }
        personRepository.deleteById(id);
    }
}

