package backend.app.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.app.application.FolderService;
import backend.app.domain.folder.FolderRequestDTO;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class FolderController {

	private final FolderService folderService;

	@PostMapping("/folders")
	public ResponseEntity<String> createFolder(@RequestBody FolderRequestDTO data) {
		try {
			String folder = folderService.createFolder(data);
			return ResponseEntity.status(HttpStatus.CREATED).body(folder);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Ocurred an error");
		}
	}

	@PostMapping("/files")
	public String uploadFile(@RequestBody String entity) {
		// TODO: process POST request

		return entity;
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
