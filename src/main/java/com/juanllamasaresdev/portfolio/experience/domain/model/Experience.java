package com.juanllamasaresdev.portfolio.experience.domain.model;

import java.util.UUID;

import lombok.Builder;

@Builder
public record Experience(UUID experienceId, String company, String position, String description, String startDate, String endDate) {
} 
