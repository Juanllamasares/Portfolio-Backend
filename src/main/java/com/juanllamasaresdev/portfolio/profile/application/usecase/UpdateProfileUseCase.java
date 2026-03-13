package com.juanllamasaresdev.portfolio.profile.application.usecase;

import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;

import java.util.UUID;

public interface UpdateProfileUseCase {
    Profile updateProfile(UUID profileId, Profile profile);
}
