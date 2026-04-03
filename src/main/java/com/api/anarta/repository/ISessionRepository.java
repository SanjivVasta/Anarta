package com.api.anarta.repository;

import com.api.anarta.model.session.Session;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ISessionRepository {

    List<Session> findAll();

    Optional<Session> findById(UUID id);

    Session save(Session session);

    void deleteById(UUID id);

    boolean existsById(UUID id);
}

