package com.api.anarta.dto.routine;

import lombok.*;

import java.util.UUID;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoutineDDTO {
	private UUID id;
	private String name;
	private String description;
	private String goal;
	private String duration;
	private String frequency;
}
