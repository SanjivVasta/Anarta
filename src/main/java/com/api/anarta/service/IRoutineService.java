package com.api.anarta.service;

import com.api.anarta.dto.routine.RoutineADTO;
import com.api.anarta.dto.routine.RoutineDDTO;

import java.util.UUID;

import java.util.List;

public interface IRoutineService {

    List<RoutineDDTO> getAllRoutines();

    RoutineDDTO getRoutineById(UUID id);

    RoutineDDTO createRoutine(RoutineADTO dto);

    RoutineDDTO updateRoutine(UUID id, RoutineADTO dto);

    void deleteRoutine(UUID id);
}

