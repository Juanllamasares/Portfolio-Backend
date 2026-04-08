package com.juanllamasaresdev.portfolio.profile.domain.exception;

public class ProfileAllreadyExistsException extends RuntimeException {
    public ProfileAllreadyExistsException(String message) {
        super("Profile already exists");
    }
}
