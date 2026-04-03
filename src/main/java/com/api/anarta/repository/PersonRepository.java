package com.api.anarta.repository;

import com.api.anarta.model.person.Person;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

@Repository
public class PersonRepository implements IPersonRepository {

    private final Map<UUID, Person> storage = new ConcurrentHashMap<>();

    public PersonRepository() {
        UUID personId1 = UUID.fromString("00000000-0000-0000-0000-000000000101");
        UUID personId2 = UUID.fromString("00000000-0000-0000-0000-000000000102");
        UUID sportId = UUID.fromString("00000000-0000-0000-0000-000000000301");
        UUID gymId = UUID.fromString("00000000-0000-0000-0000-000000000201");
        UUID routineId1 = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID routineId2 = UUID.fromString("00000000-0000-0000-0000-000000000002");

        Person ada = new Person();
        ada.setId(personId1);
        ada.setFirstName("Ada");
        ada.setLastName("Lovelace");
        ada.setHeight((short) 165);
        ada.setWeight(55.0f);
        ada.setDateOfBirth(LocalDate.of(1815, 12, 10));
        ada.setEmail("ada@example.com");
        ada.setContactNumber("0000000001");
        ada.setSportId(sportId);
        ada.setGymId(gymId);
        ada.setRoutineId(routineId1);
        storage.put(personId1, ada);

        Person alan = new Person();
        alan.setId(personId2);
        alan.setFirstName("Alan");
        alan.setLastName("Turing");
        alan.setHeight((short) 175);
        alan.setWeight(68.0f);
        alan.setDateOfBirth(LocalDate.of(1912, 6, 23));
        alan.setEmail("alan@example.com");
        alan.setContactNumber("0000000002");
        alan.setSportId(sportId);
        alan.setGymId(gymId);
        alan.setRoutineId(routineId2);
        storage.put(personId2, alan);
    }

    @Override
    public List<Person> findAll() {
        return storage.values().stream()
            .sorted(Comparator.comparing(Person::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public Optional<Person> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Person save(Person person) {
        UUID id = person.getId();
        if (id == null) {
            id = UUID.randomUUID();
            person.setId(id);
        }
        storage.put(id, person);
        return person;
    }

    @Override
    public void deleteById(UUID id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return storage.containsKey(id);
    }
}


