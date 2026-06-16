package backend.app.domain.folder.files;

import java.util.Date;
import java.util.UUID;

import backend.app.domain.folder.files.Files.Status;
import jakarta.validation.constraints.NotNull;

// Files Metadata
public record FilesRequestDTO(
		@NotNull(message = "Owner Id can't empty") UUID ownerId,
		@NotNull(message = "Folder Id can't empty") UUID folderId,
		@NotNull(message = "Filename can't empty") String filename,
		@NotNull(message = "Mimetype can't empty") String mimeType,
		@NotNull(message = "Size can't empty") Long size,
		@NotNull(message = "Status can't empty") Status status,
		Date createdAt) {
}
