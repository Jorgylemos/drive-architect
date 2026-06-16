package backend.app.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import backend.app.application.FilesService;
import backend.app.domain.folder.files.Files;
import backend.app.domain.folder.files.FilesRequestDTO;
import backend.app.domain.folder.files.FilesResponseDTO;

@RestController
@RequestMapping(path = "/files")
@RequiredArgsConstructor
public class FilesController {

	private final FilesService filesService;

	@PostMapping("/")
	public ResponseEntity<Files> uploadFile(@RequestBody FilesRequestDTO data) {
		Files files = filesService.createFile(data);

		return ResponseEntity.status(HttpStatus.CREATED).body(files);
	}

	@GetMapping("/")
	public ResponseEntity<List<FilesResponseDTO>> getFilesList() {
		List<FilesResponseDTO> files = this.filesService.getFiles();

		return ResponseEntity.status(HttpStatus.OK).body(files);
	}

}
