package com.shopson.microservices.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter 
public class RepositoryException extends RuntimeException {
    private String message;

    public RepositoryException(String message) {
        this.message = message;
    }
}
