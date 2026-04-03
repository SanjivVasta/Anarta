package com.api.anarta.service;

import com.api.anarta.dto.session.SessionADTO;
import com.api.anarta.dto.session.SessionDDTO;
import com.api.anarta.exception.NotFoundException;
import com.api.anarta.mapper.SessionMapper;
import com.api.anarta.model.session.Session;
import com.api.anarta.repository.ISessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService implements ISessionService {

    private final ISessionRepository sessionRepository;

    @Override
    public List<SessionDDTO> getAllSessions() {
        return sessionRepository.findAll().stream()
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
}
