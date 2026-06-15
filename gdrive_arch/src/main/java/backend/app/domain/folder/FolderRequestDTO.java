package backend.app.domain.folder;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record FolderRequestDTO(
		@NotNull(message = "Id can't empty") UUID id,
		@NotNull(message = "Folder name can't empty") String name,
		@NotNull(message = "Folder ownerId can't empty") UUID ownerId,
		UUID parentId) {
}
