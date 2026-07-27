package backend.app.IdentityManager.presentation.DTOs;

import java.util.UUID;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(
		@NotNull(message = "ID From Auth Provider is required") UUID id,
		@NotBlank(message = "Can't be empty") @Min(8) @Max(value = 32) String fullName,
		@NotBlank(message = "Can't be empty") @Min(6) @Max(value = 18) String displayName,
		@Nullable String avatarUrl,
		@Size(max = 255) @Nullable String biography) {

}
