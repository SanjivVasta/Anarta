package com.api.anarta.repository;

import com.api.anarta.model.routine.Routine;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class RoutineRepository implements IRoutineRepository {

    private final Map<UUID, Routine> storage = new ConcurrentHashMap<>();

    public RoutineRepository() {
        UUID id1 = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID id2 = UUID.fromString("00000000-0000-0000-0000-000000000002");

        Routine morning = new Routine();
        morning.setId(id1);
        morning.setName("Morning");
        morning.setDescription("Start your day");
        morning.setGoal("Energy");
        morning.setDuration("45 min");
        morning.setFrequency("Daily");
        storage.put(id1, morning);

        Routine evening = new Routine();
        evening.setId(id2);
        evening.setName("Evening");
        evening.setDescription("End of day workout");
        evening.setGoal("Recovery");
        evening.setDuration("30 min");
        evening.setFrequency("3x week");
        storage.put(id2, evening);
    }

    @Override
    public List<Routine> findAll() {
        return storage.values().stream()
            .sorted(Comparator.comparing(Routine::getId))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    @Override
    public Optional<Routine> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Routine save(Routine routine) {
        UUID id = routine.getId();
        if (id == null) {
            id = UUID.randomUUID();
            routine.setId(id);
        }
        storage.put(id, routine);
        return routine;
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

