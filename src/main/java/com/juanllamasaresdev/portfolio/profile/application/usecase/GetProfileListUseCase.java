package com.juanllamasaresdev.portfolio.profile.application.usecase;

import java.util.List;

import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;

public interface GetProfileListUseCase {
    List<Profile> findAll();
}
