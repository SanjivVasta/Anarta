package com.api.anarta.repository;

import com.api.anarta.model.sessionentry.SessionEntry;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class SessionEntryRepository implements ISessionEntryRepository {

    private final Map<UUID, SessionEntry> storage = new ConcurrentHashMap<>();

    public SessionEntryRepository() {
        UUID id1 = UUID.fromString("00000000-0000-0000-0000-000000000021");
        UUID id2 = UUID.fromString("00000000-0000-0000-0000-000000000022");
        UUID sessionId = UUID.fromString("00000000-0000-0000-0000-000000000011");

        SessionEntry e1 = new SessionEntry();
        e1.setId(id1);
        e1.setSessionId(sessionId);
        e1.setExerciseName("Squat");
        e1.setWeight(80.0f);
        e1.setReps(8);
        e1.setSets(4);
        e1.setNotes("Good form");
        storage.put(id1, e1);

        SessionEntry e2 = new SessionEntry();
        e2.setId(id2);
        e2.setSessionId(sessionId);
        e2.setExerciseName("Bench");
        e2.setWeight(60.0f);
        e2.setReps(10);
        e2.setSets(3);
        e2.setNotes("Controlled reps");
        storage.put(id2, e2);
    }

    @Override
    public List<SessionEntry> findAll() {
        return storage.values().stream()
            .sorted(Comparator.comparing(SessionEntry::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public Optional<SessionEntry> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<SessionEntry> findBySessionId(UUID sessionId) {
        return storage.values().stream()
            .filter(entry -> sessionId.equals(entry.getSessionId()))
            .sorted(Comparator.comparing(SessionEntry::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public SessionEntry save(SessionEntry entry) {
        UUID id = entry.getId();
        if (id == null) {
            id = UUID.randomUUID();
            entry.setId(id);
        }
        storage.put(id, entry);
        return entry;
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

