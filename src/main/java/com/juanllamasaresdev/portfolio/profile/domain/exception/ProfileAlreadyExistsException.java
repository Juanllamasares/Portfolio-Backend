package com.juanllamasaresdev.portfolio.profile.domain.exception;

public class ProfileAlreadyExistsException extends RuntimeException {
    public ProfileAlreadyExistsException(String message) {
        super("Profile already exists");
    }
}
