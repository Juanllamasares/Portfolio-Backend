package com.juanllamasaresdev.portfolio.profile.domain.model;

import lombok.*;

import java.util.UUID;

@Builder
public record Profile (UUID profileId,String fullName,String profession,String phone,String email,String photoUrl,String linkedinUrl,String githubUrl,String summary){ }
