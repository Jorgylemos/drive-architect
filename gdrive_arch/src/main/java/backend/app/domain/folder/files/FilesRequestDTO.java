package backend.app.domain.folder.files;

import jakarta.validation.constraints.NotNull;

// Files Metadata
public record FilesRequestDTO(
		@NotNull(message = "Filename can't empty") String filename,
		@NotNull(message = "Mimetype can't empty") String mimeType,
		@NotNull(message = "Size can't empty") Long size) {
}
