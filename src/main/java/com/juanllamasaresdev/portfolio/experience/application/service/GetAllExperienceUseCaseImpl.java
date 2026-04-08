package com.juanllamasaresdev.portfolio.experience.application.service;

import com.juanllamasaresdev.portfolio.experience.application.usecase.GetAllExperienceUseCase;
import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;
import com.juanllamasaresdev.portfolio.experience.domain.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllExperienceUseCaseImpl implements GetAllExperienceUseCase {

    private final ExperienceRepository experienceRepository;

    @Override
    public List<Experience> findAll() {
        return experienceRepository.findAll();
    }
}
