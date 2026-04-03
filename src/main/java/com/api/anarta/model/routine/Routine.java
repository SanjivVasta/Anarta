package com.api.anarta.model.routine;

import com.api.anarta.model.session.Session;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Routine {

    private UUID id;
    private String name;
    private String description;
    private String goal;
    private String duration;
    private String frequency;
    private List<Session> sessions;
}