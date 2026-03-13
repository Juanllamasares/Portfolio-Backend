package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto;

import jakarta.validation.constraints.*;


public record ProfileUpdateDTO(
        
        @Size(min = 3, max = 100, message = "Full name must be between 3 and 100 characters")
        String fullName,

        @Size(max = 100, message = "Profession cannot exceed 100 characters")
        String profession,

        @Pattern(
                regexp = "^\\+?[0-9\\-\\s]{7,20}$",
                message = "Invalid phone format"
        )
        String phone,

        @Email(message = "Invalid email format")
        String email,

        @Pattern(
                regexp = "^(http|https)://.*$",
                message = "Invalid photo URL"
        )
        String photoUrl,

        @Pattern(
                regexp = "^(http|https)://(www\\.)?linkedin\\.com/.*$",
                message = "Invalid LinkedIn URL"
        )
        String linkedinUrl,

        @Pattern(
                regexp = "^(http|https)://(www\\.)?github\\.com/.*$",
                message = "Invalid GitHub URL"
        )
        String githubUrl,

        @Size(max = 500, message = "Summary cannot exceed 500 characters")
        String summary
) {
}
