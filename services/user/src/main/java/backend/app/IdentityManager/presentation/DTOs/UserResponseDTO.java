package backend.app.IdentityManager.presentation.DTOs;

import java.util.Date;
import java.util.UUID;

import backend.app.IdentityManager.domain.user.User.Status;

public record UserResponseDTO(
		UUID id,
		String fullName,
		String displayName,
		String avatarUrl,
		String biography,
		Status status,
		Date createdAt,
		Date updatedAt) {

}
