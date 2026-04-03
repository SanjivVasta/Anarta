package com.api.anarta.service;

import com.api.anarta.dto.routine.RoutineADTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.exception.NotFoundException;
import com.api.anarta.mapper.RoutineMapper;
import com.api.anarta.model.routine.Routine;
import com.api.anarta.repository.IRoutineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoutineService implements IRoutineService {

    private final IRoutineRepository routineRepository;

    @Override
    public List<RoutineDDTO> getAllRoutines() {
        return routineRepository.findAll().stream()
            .map(RoutineMapper::toDisplayDto)
            .toList();
    }

    @Override
    public RoutineDDTO getRoutineById(UUID id) {
        Routine routine = routineRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Routine", id));
        return RoutineMapper.toDisplayDto(routine);
    }

    @Override
    public RoutineDDTO createRoutine(RoutineADTO dto) {
        Routine routine = RoutineMapper.toModel(dto);
        Routine saved = routineRepository.save(routine);
        return RoutineMapper.toDisplayDto(saved);
    }

    @Override
    public RoutineDDTO updateRoutine(UUID id, RoutineADTO dto) {
        Routine existing = routineRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Routine", id));

        Routine updated = RoutineMapper.merge(existing, dto);
        updated.setId(id);
        Routine saved = routineRepository.save(updated);
        return RoutineMapper.toDisplayDto(saved);
    }

    @Override
    public void deleteRoutine(UUID id) {
        if (!routineRepository.existsById(id)) {
            throw new NotFoundException("Routine", id);
        }
        routineRepository.deleteById(id);
    }
}
