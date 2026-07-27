package backend.app.IdentityManager.presentation.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.app.IdentityManager.application.commands.RegisterUser.RegisterUserCommand;
import backend.app.IdentityManager.application.commands.RegisterUser.RegisterUserCommandHandler;
import backend.app.IdentityManager.presentation.DTOs.UserRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/users")
@RequiredArgsConstructor
public class UserController {

	private final RegisterUserCommandHandler register;

	@GetMapping
	public ResponseEntity<String> getMethod() {
		return ResponseEntity.ok("Hello, World");
	}

	@PostMapping
	public ResponseEntity<Void> postMethod(@Valid @RequestBody UserRequestDTO data) {

		RegisterUserCommand command = new RegisterUserCommand(
				data.id(),
				data.fullName(),
				data.displayName(),
				data.avatarUrl(),
				data.biography());

		register.handle(command);

		return ResponseEntity.status(201).build();
	}
}
