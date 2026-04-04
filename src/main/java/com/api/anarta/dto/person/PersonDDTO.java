package com.api.anarta.dto.person;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonDDTO {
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