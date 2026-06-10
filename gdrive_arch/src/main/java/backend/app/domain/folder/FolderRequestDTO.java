package backend.app.domain.folder;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record FolderRequestDTO(
		UUID id,
		@NotNull(message = "Folder name can't empty") String name,
		UUID parentId) {
}
