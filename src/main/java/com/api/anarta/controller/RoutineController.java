package com.api.anarta.controller;

import com.api.anarta.dto.routine.RoutineADTO;
import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.service.IRoutineService;
import com.api.anarta.service.ISessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class RoutineController implements IRoutineController {

    private final IRoutineService routineService;
    private final ISessionService sessionService;

    @Override
    public ResponseEntity<List<RoutineDDTO>> getAllRoutines() {
        return ResponseEntity.ok(routineService.getAllRoutines());
    }

    @Override
    public ResponseEntity<RoutineDDTO> getRoutineById(UUID id) {
        return ResponseEntity.ok(routineService.getRoutineById(id));
    }

    @Override
    public ResponseEntity<RoutineDDTO> createRoutine(RoutineADTO routineADTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(routineService.createRoutine(routineADTO));
    }

    @Override
    public ResponseEntity<RoutineDDTO> updateRoutine(UUID id, RoutineADTO routineADTO) {
        return ResponseEntity.ok(routineService.updateRoutine(id, routineADTO));
    }

    @Override
    public ResponseEntity<Void> deleteRoutine(UUID id) {
        routineService.deleteRoutine(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<SessionDDTO>> getSessionsForRoutine(UUID id) {
        return ResponseEntity.ok(sessionService.getSessionsForRoutine(id));
    }

    @Override
    public ResponseEntity<SessionDDTO> addSessionToRoutine(UUID routineId, UUID sessionId) {
        return ResponseEntity.ok(sessionService.addSessionToRoutine(sessionId, routineId));
    }
}


