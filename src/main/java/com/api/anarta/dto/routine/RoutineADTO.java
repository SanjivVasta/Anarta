package com.api.anarta.dto.routine;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoutineADTO {
	@NotBlank(message = "Routine name is required")
	private String name;
	private String description;
	private String goal;
	private String duration;
	private String frequency;
}
