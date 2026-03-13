package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record ProfileResDTO(
        UUID profileId, String fullName, String profession, String phone, String email, String photoUrl, String linkedinUrl, String githubUrl, String summary
) {
}
