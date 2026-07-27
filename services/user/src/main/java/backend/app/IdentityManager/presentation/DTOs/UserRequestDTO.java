package backend.app.IdentityManager.presentation.DTOs;

import java.util.UUID;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(
		@NotNull(message = "ID From Auth Provider is required") UUID id,
		@NotBlank(message = "Can't be empty") @Size(min = 8, max = 32) String fullName,
		@NotBlank(message = "Can't be empty") @Size(min = 6, max = 18) String displayName,
		@Nullable String avatarUrl,
		@Nullable @Size(max = 255) String biography) {
}
