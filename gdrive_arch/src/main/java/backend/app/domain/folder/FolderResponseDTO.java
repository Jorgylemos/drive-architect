package backend.app.domain.folder;

import java.util.UUID;

public record FolderResponseDTO(
		UUID id,
		String name,
		UUID ownerId,
		UUID parentId) {
}
