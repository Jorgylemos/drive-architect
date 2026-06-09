package backend.app.domain.folder;

import jakarta.validation.constraints.NotNull;

public record FolderRequestDTO(
		@NotNull(message = "Folder name can't empty") String name) {
}
