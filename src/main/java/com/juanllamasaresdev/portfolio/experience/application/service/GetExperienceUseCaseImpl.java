package com.juanllamasaresdev.portfolio.experience.application.service;

import com.juanllamasaresdev.portfolio.experience.application.usecase.GetExperienceUseCase;
import com.juanllamasaresdev.portfolio.experience.domain.exception.ExperienceNotFoundException;
import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;
import com.juanllamasaresdev.portfolio.experience.domain.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetExperienceUseCaseImpl implements GetExperienceUseCase {

    private final ExperienceRepository experienceRepository;

    @Override
    public Optional<Experience> findById(UUID experienceId) {
        return Optional.of(experienceRepository.findById(experienceId).orElseThrow(()-> new ExperienceNotFoundException("Experience not found with id: " + experienceId)));
    }
}
