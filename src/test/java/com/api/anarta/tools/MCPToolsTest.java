package com.api.anarta.tools;

import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.service.IPersonService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class MCPToolsTest {

    private final IPersonService personService = mock(IPersonService.class);
    private final MCPTools mcpTools = new MCPTools(personService);

    @Test
    void getRoutinesForPersonDelegatesToPersonService() {
        UUID personId = UUID.randomUUID();
        List<RoutineDDTO> expected = List.of(
            new RoutineDDTO(UUID.randomUUID(), "Push", "Upper body", "Strength", "30m", "Daily")
        );

        when(personService.getRoutinesForPerson(personId)).thenReturn(expected);

        List<RoutineDDTO> result = mcpTools.getRoutinesForPerson(personId.toString());

        assertEquals(expected, result);
        verify(personService).getRoutinesForPerson(personId);
    }

    @Test
    void getRoutinesForPersonThrowsWhenPersonIdIsBlank() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> mcpTools.getRoutinesForPerson(" ")
        );

        assertEquals("personId is required", ex.getMessage());
    }

    @Test
    void getRoutinesForPersonThrowsWhenPersonIdIsInvalidUuid() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> mcpTools.getRoutinesForPerson("not-a-uuid")
        );

        assertEquals("personId must be a valid UUID", ex.getMessage());
    }
}

