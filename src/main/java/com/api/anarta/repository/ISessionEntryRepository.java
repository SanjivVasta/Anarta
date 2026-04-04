package com.api.anarta.repository;

import com.api.anarta.model.sessionentry.SessionEntry;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ISessionEntryRepository {

    List<SessionEntry> findAll();

    Optional<SessionEntry> findById(UUID id);

    List<SessionEntry> findBySessionId(UUID sessionId);

    SessionEntry save(SessionEntry entry);

    void deleteById(UUID id);

    boolean existsById(UUID id);
}

