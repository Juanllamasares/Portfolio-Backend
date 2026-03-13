package com.juanllamasaresdev.portfolio.profile.application.service;

import com.juanllamasaresdev.portfolio.profile.application.usecase.CreateProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.domain.exception.ProfileAllreadyExistsException;
import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;
import com.juanllamasaresdev.portfolio.profile.domain.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateProfileUseCaseImpl implements CreateProfileUseCase {

    private final ProfileRepository profileRepository;

    @Override
    public Profile createProfile(Profile profile) {
        if(!profileRepository.findAll().isEmpty()) {
            throw new ProfileAllreadyExistsException("Profile already exists");
        }
        return profileRepository.save(profile);
    }
}
