package com.api.anarta.service;

import com.api.anarta.dto.sessionentry.SessionEntryADTO;
import com.api.anarta.dto.sessionentry.SessionEntryDDTO;

import java.util.List;
import java.util.UUID;

public interface ISessionEntryService {

    List<SessionEntryDDTO> getAllSessionEntries();

    SessionEntryDDTO getSessionEntryById(UUID id);

    SessionEntryDDTO createSessionEntry(SessionEntryADTO dto);

    SessionEntryDDTO updateSessionEntry(UUID id, SessionEntryADTO dto);

    void deleteSessionEntry(UUID id);
}

