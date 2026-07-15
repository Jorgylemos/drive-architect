package app.backend.domain.entities.user;

import java.util.UUID;

import app.backend.domain.entities.user.User.UserStatus;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UserRequestDTO(
		@NotNull(message = "Can't empty") UUID id,
		@NotNull(message = "Can't empty") @Min(value = 8) @Max(value = 32) String fullName,
		@NotNull(message = "Can't empty") @Min(value = 6) @Max(value = 18) String displayName,
		@Nullable String avatarUrl,
		@Nullable String biography,
		@NotNull(message = "Can't empty") UserStatus status) {
}
