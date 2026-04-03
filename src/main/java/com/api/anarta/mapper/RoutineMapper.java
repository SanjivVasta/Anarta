package com.api.anarta.mapper;

import com.api.anarta.dto.routine.RoutineADTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.model.routine.Routine;
import lombok.experimental.UtilityClass;

@UtilityClass
public class RoutineMapper {

    public Routine toModel(RoutineADTO dto) {
        Routine routine = new Routine();
        routine.setName(dto.getName());
        routine.setDescription(dto.getDescription());
        routine.setGoal(dto.getGoal());
        routine.setDuration(dto.getDuration());
        routine.setFrequency(dto.getFrequency());
        return routine;
    }

    public RoutineDDTO toDisplayDto(Routine routine) {
        return new RoutineDDTO(
            routine.getId(),
            routine.getName(),
            routine.getDescription(),
            routine.getGoal(),
            routine.getDuration(),
            routine.getFrequency()
        );
    }

    public Routine merge(Routine existing, RoutineADTO dto) {
        Routine routine = new Routine();
        routine.setId(existing.getId());
        routine.setName(dto.getName());
        routine.setDescription(dto.getDescription());
        routine.setGoal(dto.getGoal());
        routine.setDuration(dto.getDuration());
        routine.setFrequency(dto.getFrequency());
        return routine;
    }
}

