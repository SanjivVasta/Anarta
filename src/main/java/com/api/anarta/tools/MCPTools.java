package com.api.anarta.tools;

import com.api.anarta.dto.routine.RoutineDDTO;
import com.api.anarta.service.IPersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MCPTools {

    private final IPersonService personService;

    // First MCP tool: resolve a person id and return routines assigned to that person.
    @Tool(name = "getRoutinesForPerson", description = "Get all routines assigned to a person by UUID.")
    public List<RoutineDDTO> getRoutinesForPerson(
            @ToolParam(description = "Person ID as UUID string") String personId) {
        if (personId == null || personId.isBlank()) {
            throw new IllegalArgumentException("personId is required");
        }

        UUID parsedPersonId;
        try {
            parsedPersonId = UUID.fromString(personId);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("personId must be a valid UUID", ex);
        }

        return personService.getRoutinesForPerson(parsedPersonId);
    }
}
