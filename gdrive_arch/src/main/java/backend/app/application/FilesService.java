package backend.app.application;

import org.springframework.stereotype.Service;

import backend.app.domain.folder.exceptions.FileAlreadyExistsException;
import backend.app.domain.folder.files.Files;
import backend.app.domain.folder.files.FilesRequestDTO;
import backend.app.infra.mapper.FilesMapper;
import backend.app.infra.repositrories.FilesRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FilesService {

	private final FilesMapper mapper;
	private final FilesRepository filesRepository;

	public void createFile(FilesRequestDTO file) {

		Boolean fileExists = filesRepository.existsFilesByFilenameAndFolderId(file.filename(), file.folderid());

		if (fileExists) {
			throw new FileAlreadyExistsException("File Already Exists");
		}

		Files newFile = mapper.toEntiy(file);

		this.filesRepository.save(newFile);
	}
}
