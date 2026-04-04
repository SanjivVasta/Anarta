package com.api.anarta.repository;

import com.api.anarta.model.person.Person;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IPersonRepository {

    List<Person> findAll();

    Optional<Person> findById(UUID id);

    Person save(Person person);

    void deleteById(UUID id);

    boolean existsById(UUID id);
}
