package com.api.anarta.dto.sessionentry;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionEntryDDTO {
	private UUID id;
	private UUID sessionId;
	private String exerciseName;
	private Float weight;
	private Integer reps;
	private Integer sets;
	private String notes;
}
