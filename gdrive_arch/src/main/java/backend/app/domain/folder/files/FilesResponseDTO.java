package backend.app.domain.folder.files;

import java.util.Date;
import java.util.UUID;

public record FilesResponseDTO(
		UUID id,
		UUID ownerId,
		UUID folderid,
		String filename,
		String mimeType,
		Long size,
		Date createdAt,
		Status status) {
}
