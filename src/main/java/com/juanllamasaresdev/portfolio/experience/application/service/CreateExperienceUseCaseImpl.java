package com.juanllamasaresdev.portfolio.experience.application.service;

import com.juanllamasaresdev.portfolio.experience.application.usecase.CreateExperienceUseCase;
import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;
import com.juanllamasaresdev.portfolio.experience.domain.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateExperienceUseCaseImpl implements CreateExperienceUseCase {
    private final ExperienceRepository experienceRepository;
    @Override
    public Experience save(Experience experience) {
        return experienceRepository.save(experience);
    }
}
