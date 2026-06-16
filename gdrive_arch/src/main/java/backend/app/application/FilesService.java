package backend.app.application;

import java.util.List;

import org.springframework.stereotype.Service;

import backend.app.domain.folder.exceptions.FileAlreadyExistsException;
import backend.app.domain.folder.files.Files;
import backend.app.domain.folder.files.FilesRequestDTO;
import backend.app.domain.folder.files.FilesResponseDTO;
import backend.app.infra.mapper.FilesMapper;
import backend.app.infra.repositrories.FilesRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FilesService {

	private final FilesMapper mapper;
	private final FilesRepository filesRepository;

	public Files createFile(FilesRequestDTO file) {

		Boolean fileExists = filesRepository.existsFilesByFilenameAndFolderId(file.filename(), file.folderId());

		if (fileExists) {
			throw new FileAlreadyExistsException("File Already Exists");
		}

		Files newFile = mapper.toEntiy(file);

		System.out.println(newFile);

		// this.filesRepository.save(newFile);
	
		return newFile;
	}

	public List<FilesResponseDTO> getFiles() {
		return filesRepository.findAll()
			.stream()
			.map(file -> this.mapper.toDto(file))
			.toList();
		
	}
}
