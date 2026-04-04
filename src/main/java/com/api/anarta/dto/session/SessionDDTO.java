package com.api.anarta.dto.session;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionDDTO {
	private UUID id;
	private UUID personId;
	private UUID routineId;
	private UUID gymId;
	private LocalDate sessionDate;
	private String sessionTime;
}
