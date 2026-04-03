package com.api.anarta.mapper;

import com.api.anarta.dto.person.PersonADTO;
import com.api.anarta.dto.person.PersonDDTO;
import com.api.anarta.model.person.Person;
import lombok.experimental.UtilityClass;

@UtilityClass
public class PersonMapper {

    public Person toModel(PersonADTO dto) {
        Person person = new Person();
        person.setFirstName(dto.getFirstName());
        person.setLastName(dto.getLastName());
        person.setHeight(dto.getHeight());
        person.setWeight(dto.getWeight());
        person.setDateOfBirth(dto.getDateOfBirth());
        person.setEmail(dto.getEmail());
        person.setContactNumber(dto.getContactNumber());
        person.setSportId(dto.getSportId());
        person.setGymId(dto.getGymId());
        person.setRoutineId(dto.getRoutineId());
        return person;
    }

    public PersonDDTO toDisplayDto(Person person) {
        PersonDDTO dto = new PersonDDTO();
        dto.setId(person.getId());
        dto.setFirstName(person.getFirstName());
        dto.setLastName(person.getLastName());
        dto.setHeight(person.getHeight());
        dto.setWeight(person.getWeight());
        dto.setDateOfBirth(person.getDateOfBirth());
        dto.setEmail(person.getEmail());
        dto.setContactNumber(person.getContactNumber());
        dto.setSportId(person.getSportId());
        dto.setGymId(person.getGymId());
        dto.setRoutineId(person.getRoutineId());
        return dto;
    }

    public Person merge(Person existing, PersonADTO dto) {
        Person merged = new Person();
        merged.setId(existing.getId());
        merged.setFirstName(dto.getFirstName());
        merged.setLastName(dto.getLastName());
        merged.setHeight(dto.getHeight());
        merged.setWeight(dto.getWeight());
        merged.setDateOfBirth(dto.getDateOfBirth());
        merged.setEmail(dto.getEmail());
        merged.setContactNumber(dto.getContactNumber());
        merged.setSportId(dto.getSportId());
        merged.setGymId(dto.getGymId());
        merged.setRoutineId(dto.getRoutineId());
        return merged;
    }
}


