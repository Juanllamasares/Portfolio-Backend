package com.juanllamasaresdev.portfolio.experience.domain.exception;

public class ExperienceNotFoundException extends RuntimeException{
    public ExperienceNotFoundException(String messaje){
        super ("Experience not found");
    }
}
