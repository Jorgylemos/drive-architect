package backend.app.domain.folder.files;

import java.util.Date;
import java.util.UUID;

import backend.app.domain.folder.files.Files.Status;

public record FilesResponseDTO(
		UUID id,
		UUID ownerId,
		UUID folderId,
		String filename,
		String mimeType,
		Long size,
		Date createdAt,
		Status status) {
}
