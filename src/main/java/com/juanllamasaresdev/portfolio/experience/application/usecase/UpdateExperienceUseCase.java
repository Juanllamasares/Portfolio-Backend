package com.juanllamasaresdev.portfolio.experience.application.usecase;

import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;

import java.util.UUID;

public interface UpdateExperienceUseCase {
    Experience updateExperience(UUID experienceId, Experience experience);
}
