package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record ProfileReqDTO(

        @NotBlank(message = "Full name is required")
        @Size(min = 3, max = 100, message = "Full name must be between 3 and 100 characters")
        String fullName,

        @NotBlank(message = "Profession is required")
        @Size(max = 100)
        String profession,

        @Pattern(
                regexp = "^\\+?[0-9\\-\\s]{7,20}$",
                message = "Invalid phone format"
        )
        String phone,

        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email,

        @Pattern(
                regexp = "^(http|https)://.*$",
                message = "Photo URL must be a valid URL"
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
