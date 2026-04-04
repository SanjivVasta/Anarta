package com.api.anarta.repository;

import com.api.anarta.model.session.Session;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class SessionRepository implements ISessionRepository {

    private final Map<UUID, Session> storage = new ConcurrentHashMap<>();

    public SessionRepository() {
        UUID id1 = UUID.fromString("00000000-0000-0000-0000-000000000011");
        UUID id2 = UUID.fromString("00000000-0000-0000-0000-000000000012");
        UUID personId = UUID.fromString("00000000-0000-0000-0000-000000000101");
        UUID routineId = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID gymId = UUID.fromString("00000000-0000-0000-0000-000000000201");

        Session s1 = new Session();
        s1.setId(id1);
        s1.setPersonId(personId);
        s1.setRoutineId(routineId);
        s1.setGymId(gymId);
        s1.setSessionDate(LocalDate.now());
        s1.setSessionTime("08:00");
        storage.put(id1, s1);

        Session s2 = new Session();
        s2.setId(id2);
        s2.setPersonId(personId);
        s2.setRoutineId(routineId);
        s2.setGymId(gymId);
        s2.setSessionDate(LocalDate.now().minusDays(1));
        s2.setSessionTime("18:00");
        storage.put(id2, s2);
    }

    @Override
    public List<Session> findAll() {
        return storage.values().stream()
            .sorted(Comparator.comparing(Session::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public Optional<Session> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Session> findByPersonId(UUID personId) {
        return storage.values().stream()
            .filter(session -> personId.equals(session.getPersonId()))
            .sorted(Comparator.comparing(Session::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public List<Session> findByRoutineId(UUID routineId) {
        return storage.values().stream()
            .filter(session -> routineId.equals(session.getRoutineId()))
            .sorted(Comparator.comparing(Session::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public Session save(Session session) {
        UUID id = session.getId();
        if (id == null) {
            id = UUID.randomUUID();
            session.setId(id);
        }
        storage.put(id, session);
        return session;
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

