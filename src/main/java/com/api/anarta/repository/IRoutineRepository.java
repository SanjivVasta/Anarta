package com.api.anarta.repository;

import com.api.anarta.model.routine.Routine;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IRoutineRepository {

    List<Routine> findAll();

    Optional<Routine> findById(UUID id);

    Routine save(Routine routine);

    void deleteById(UUID id);

    boolean existsById(UUID id);
}

