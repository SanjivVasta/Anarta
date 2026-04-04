package com.api.anarta.dto.sessionentry;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionEntryADTO {
	@NotNull(message = "Session id is required")
	private UUID sessionId;
	@NotBlank(message = "Exercise name is required")
	private String exerciseName;
	private Float weight;
	private Integer reps;
	private Integer sets;
	private String notes;
}
