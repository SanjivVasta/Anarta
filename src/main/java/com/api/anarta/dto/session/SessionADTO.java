package com.api.anarta.dto.session;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionADTO {
	@NotNull(message = "Person id is required")
	private UUID personId;
	@NotNull(message = "Routine id is required")
	private UUID routineId;
	private UUID gymId;
	private LocalDate sessionDate;
	private String sessionTime;
}
