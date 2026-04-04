package com.api.anarta.service;

import com.api.anarta.dto.sessionentry.SessionEntryADTO;
import com.api.anarta.dto.sessionentry.SessionEntryDDTO;
import com.api.anarta.exception.NotFoundException;
import com.api.anarta.mapper.SessionEntryMapper;
import com.api.anarta.model.sessionentry.SessionEntry;
import com.api.anarta.repository.ISessionRepository;
import com.api.anarta.repository.ISessionEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionEntryService implements ISessionEntryService {

    private final ISessionEntryRepository sessionEntryRepository;
    private final ISessionRepository sessionRepository;

    @Override
    public List<SessionEntryDDTO> getAllSessionEntries() {
        return sessionEntryRepository.findAll().stream()
            .map(SessionEntryMapper::toDisplayDto)
            .toList();
    }

    @Override
    public List<SessionEntryDDTO> getEntriesForSession(UUID sessionId) {
        return sessionEntryRepository.findBySessionId(sessionId).stream()
            .map(SessionEntryMapper::toDisplayDto)
            .toList();
    }

    @Override
    public SessionEntryDDTO getSessionEntryById(UUID id) {
        SessionEntry entry = sessionEntryRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("SessionEntry", id));
        return SessionEntryMapper.toDisplayDto(entry);
    }

    @Override
    public SessionEntryDDTO createSessionEntry(SessionEntryADTO dto) {
        SessionEntry entry = SessionEntryMapper.toModel(dto);
        SessionEntry saved = sessionEntryRepository.save(entry);
        return SessionEntryMapper.toDisplayDto(saved);
    }

    @Override
    public SessionEntryDDTO addSessionEntryToSession(UUID sessionId, SessionEntryADTO dto) {
        if (!sessionRepository.existsById(sessionId)) {
            throw new NotFoundException("Session", sessionId);
        }

        SessionEntry entry = SessionEntryMapper.toModel(dto);
        entry.setSessionId(sessionId);
        SessionEntry saved = sessionEntryRepository.save(entry);
        return SessionEntryMapper.toDisplayDto(saved);
    }

    @Override
    public SessionEntryDDTO updateSessionEntry(UUID id, SessionEntryADTO dto) {
        SessionEntry existing = sessionEntryRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("SessionEntry", id));

        SessionEntry updated = SessionEntryMapper.merge(existing, dto);
        updated.setId(id);
        SessionEntry saved = sessionEntryRepository.save(updated);
        return SessionEntryMapper.toDisplayDto(saved);
    }

    @Override
    public void deleteSessionEntry(UUID id) {
        if (!sessionEntryRepository.existsById(id)) {
            throw new NotFoundException("SessionEntry", id);
        }
        sessionEntryRepository.deleteById(id);
    }
}
