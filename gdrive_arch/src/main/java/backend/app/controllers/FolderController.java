package backend.app.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.app.application.FolderService;
import backend.app.domain.folder.FolderRequestDTO;
import backend.app.domain.folder.FolderResponseDTO;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(path = "/folders")
@RequiredArgsConstructor
public class FolderController {

	private final FolderService folderService;

	@PostMapping
	public ResponseEntity<String> createFolder(@RequestBody FolderRequestDTO data) {
		String folder = this.folderService.createFolder(data);
		return ResponseEntity.status(HttpStatus.CREATED).body(folder);
	}

	@PutMapping
	public ResponseEntity<String> updateFolder(@RequestBody FolderRequestDTO data) {
		String folder = this.folderService.updateFolder(data.id(), data.name(), data.parentId());

		return ResponseEntity.status(HttpStatus.ACCEPTED).body(folder);
	}

	@PostMapping("/files")
	public String uploadFile(@RequestBody String entity) {
		// TODO: process POST request

		return entity;
	}

	@GetMapping
	public ResponseEntity<List<FolderResponseDTO>> getMethodName() {
		List<FolderResponseDTO> folders = this.folderService.listAllFolders();

		return ResponseEntity.status(HttpStatus.ACCEPTED).body(folders);
	}

	@GetMapping("/files/{file_id}/download")
	public String downloadFile(@PathVariable UUID file_id) {
		return new String();
	}

	@GetMapping("/files/changes")
	public String syncFile(@RequestParam String since) {
		return new String();
	}

}
