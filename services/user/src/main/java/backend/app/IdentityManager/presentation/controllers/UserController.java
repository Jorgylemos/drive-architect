package backend.app.IdentityManager.presentation.controllers;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.app.IdentityManager.application.commands.RegisterUser.RegisterUserCommand;
import backend.app.IdentityManager.application.commands.RegisterUser.RegisterUserCommandHandler;
import backend.app.IdentityManager.application.queries.User.FindUserQueryHandler;
import backend.app.IdentityManager.presentation.DTOs.UserRequestDTO;
import backend.app.IdentityManager.presentation.DTOs.UserResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping(path = "/users")
@RequiredArgsConstructor
public class UserController {

	private final RegisterUserCommandHandler register;
	private final FindUserQueryHandler findUserHandler;

	@GetMapping("/${id}")
	public ResponseEntity<UserResponseDTO> getMethodName(@PathVariable UUID id) {
		UserResponseDTO response = findUserHandler.handle(id);

		return ResponseEntity.ok(response);
	}

	@PostMapping
	public ResponseEntity<Void> registerUser(@Valid @RequestBody UserRequestDTO data) {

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
