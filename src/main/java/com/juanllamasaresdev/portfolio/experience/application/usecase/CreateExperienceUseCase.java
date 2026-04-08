package com.juanllamasaresdev.portfolio.experience.application.usecase;

import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;

public interface CreateExperienceUseCase {
    Experience save(Experience experience);
}
