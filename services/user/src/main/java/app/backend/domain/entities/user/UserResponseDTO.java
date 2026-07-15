package app.backend.domain.entities.user;

import java.util.Date;
import java.util.UUID;

import app.backend.domain.entities.user.User.UserStatus;

public record UserResponseDTO(
		UUID id,
		String fullName,
		String displayName,
		String avatarUrl,
		String biography,
		UserStatus status,
		Date createdAt,
		Date updatedAt) {
}
