package com.juanllamasaresdev.portfolio.experience.application.usecase;

import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;

import java.util.List;

public interface GetAllExperienceUseCase {
    List<Experience> findAll();
}
