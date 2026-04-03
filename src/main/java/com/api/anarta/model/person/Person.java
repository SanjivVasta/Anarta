package com.api.anarta.model.person;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Person {
	private UUID id;
	private String firstName;
	private String lastName;
	private Short height;
	private Float weight;
	private LocalDate dateOfBirth;
	private String email;
	private String contactNumber;
	private UUID sportId;
	private UUID gymId;
	private UUID routineId;
}

