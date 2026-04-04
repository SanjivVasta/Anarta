package com.api.anarta.service;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.dto.session.SessionSummaryDDTO;
import com.api.anarta.exception.NotFoundException;
import com.api.anarta.mapper.SessionMapper;
import com.api.anarta.model.session.Session;
import com.api.anarta.model.sessionentry.SessionEntry;
import com.api.anarta.repository.IRoutineRepository;
import com.api.anarta.repository.ISessionEntryRepository;
import com.api.anarta.repository.ISessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService implements ISessionService {

    private final ISessionRepository sessionRepository;
    private final IRoutineRepository routineRepository;
    private final ISessionEntryRepository sessionEntryRepository;

    @Override
    public List<SessionDDTO> getAllSessions() {
        return sessionRepository.findAll().stream()
            .map(SessionMapper::toDisplayDto)
            .toList();
    }

    @Override
    public List<SessionDDTO> getSessionsForPerson(UUID personId) {
        return sessionRepository.findByPersonId(personId).stream()
            .map(SessionMapper::toDisplayDto)
            .toList();
    }

    @Override
    public List<SessionDDTO> getSessionsForRoutine(UUID routineId) {
        return sessionRepository.findByRoutineId(routineId).stream()
            .map(SessionMapper::toDisplayDto)
            .toList();
    }

    @Override
    public SessionDDTO getSessionById(UUID id) {
        Session session = sessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Session", id));
        return SessionMapper.toDisplayDto(session);
    }

    @Override
    public SessionDDTO createSession(SessionADTO dto) {
        Session session = SessionMapper.toModel(dto);
        Session saved = sessionRepository.save(session);
        return SessionMapper.toDisplayDto(saved);
    }

    @Override
    public SessionDDTO updateSession(UUID id, SessionADTO dto) {
        Session existing = sessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Session", id));

        Session updated = SessionMapper.merge(existing, dto);
        updated.setId(id);
        Session saved = sessionRepository.save(updated);
        return SessionMapper.toDisplayDto(saved);
    }

    @Override
    public void deleteSession(UUID id) {
        if (!sessionRepository.existsById(id)) {
            throw new NotFoundException("Session", id);
        }
        sessionRepository.deleteById(id);
    }

    @Override
    public SessionDDTO addSessionToRoutine(UUID sessionId, UUID routineId) {
        Session session = sessionRepository.findById(sessionId)
            .orElseThrow(() -> new NotFoundException("Session", sessionId));

        if(!routineRepository.existsById(routineId)) {
            throw new NotFoundException("Routine", routineId);
        }
        session.setRoutineId(routineId);
        Session saved = sessionRepository.save(session);

        return SessionMapper.toDisplayDto(saved);
    }

    @Override
    public SessionDDTO removeRoutineFromSession(UUID sessionId) {
        Session session = sessionRepository.findById(sessionId)
            .orElseThrow(() -> new NotFoundException("Session", sessionId));

        session.setRoutineId(null);
        Session saved = sessionRepository.save(session);
        return SessionMapper.toDisplayDto(saved);
    }

    @Override
    public SessionSummaryDDTO getSessionSummary(UUID sessionId) {
        Session session = sessionRepository.findById(sessionId)
            .orElseThrow(() -> new NotFoundException("Session", sessionId));

        List<SessionEntry> entries = sessionEntryRepository.findBySessionId(sessionId);
        return buildSummary(session, entries);
    }

    @Override
    public SessionSummaryDDTO getLatestSessionSummaryForPerson(UUID personId) {
        List<Session> sessions = sessionRepository.findByPersonId(personId);
        if (sessions.isEmpty()) {
            throw new NotFoundException("Session for person", personId);
        }

        Session latest = sessions.stream()
            .max(java.util.Comparator
                .comparing(Session::getSessionDate, java.util.Comparator.nullsLast(java.util.Comparator.naturalOrder()))
                .thenComparing(Session::getSessionTime, java.util.Comparator.nullsLast(java.util.Comparator.naturalOrder())))
            .orElseThrow(() -> new NotFoundException("Session for person", personId));

        List<SessionEntry> entries = sessionEntryRepository.findBySessionId(latest.getId());
        return buildSummary(latest, entries);
    }

    private SessionSummaryDDTO buildSummary(Session session, List<SessionEntry> entries) {
        int entryCount = entries.size();
        int totalSets = entries.stream().mapToInt(entry -> entry.getSets() == null ? 0 : entry.getSets()).sum();
        int totalReps = entries.stream()
            .mapToInt(entry -> (entry.getReps() == null ? 0 : entry.getReps()) * (entry.getSets() == null ? 0 : entry.getSets()))
            .sum();
        double totalVolume = entries.stream()
            .mapToDouble(entry -> (entry.getWeight() == null ? 0.0 : entry.getWeight())
                * (entry.getReps() == null ? 0 : entry.getReps())
                * (entry.getSets() == null ? 0 : entry.getSets()))
            .sum();

        return new SessionSummaryDDTO(
            session.getId(),
            session.getPersonId(),
            session.getRoutineId(),
            session.getSessionDate(),
            session.getSessionTime(),
            entryCount,
            totalSets,
            totalReps,
            totalVolume
        );
    }
}
