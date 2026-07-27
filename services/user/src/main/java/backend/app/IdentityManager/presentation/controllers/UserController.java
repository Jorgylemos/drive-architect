package backend.app.IdentityManager.presentation.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@RequestMapping(path = "/users")
@RequiredArgsConstructor
public class UserController {

	@GetMapping
	public ResponseEntity<String> getMethod() {
		return ResponseEntity.ok("Hello, World");
	}

	@PostMapping
	public ResponseEntity<String> postMethod(@RequestBody String data) {
		return ResponseEntity.ok("Hello, World");
	}
}
