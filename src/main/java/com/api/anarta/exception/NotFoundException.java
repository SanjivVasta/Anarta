package com.api.anarta.exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String resourceName, Object id) {
        super(resourceName + " with id " + id + " was not found");
    }
}

