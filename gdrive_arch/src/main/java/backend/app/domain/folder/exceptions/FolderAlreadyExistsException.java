package backend.app.domain.folder.exceptions;

public class FolderAlreadyExistsException extends RuntimeException {
	public FolderAlreadyExistsException(String message) {
		super(message);
	}
}
