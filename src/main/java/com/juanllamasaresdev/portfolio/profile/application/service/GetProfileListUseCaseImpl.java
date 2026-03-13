package com.juanllamasaresdev.portfolio.profile.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.juanllamasaresdev.portfolio.profile.application.usecase.GetProfileListUseCase;
import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;
import com.juanllamasaresdev.portfolio.profile.domain.repository.ProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetProfileListUseCaseImpl implements GetProfileListUseCase {
    private final ProfileRepository profileRepository;
    
    @Override
    public List<Profile> findAll() {
        return profileRepository.findAll();
    }
    
}
