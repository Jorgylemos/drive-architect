package app.backend.presentation;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.backend.application.services.user.UserService;
import app.backend.domain.entities.user.User;
import app.backend.domain.entities.user.UserRequestDTO;
import app.backend.domain.entities.user.UserResponseDTO;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/users")
public class UserController {

	private UserService userService;

	// Temporary Method, no production.
	@GetMapping
	public ResponseEntity<List<UserResponseDTO>> listAllUsers() {

		List<UserResponseDTO> users = userService.listAllUsers();

		return ResponseEntity.ok(users);
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserResponseDTO> getUserData(@PathVariable UUID id) {

		UserResponseDTO user = userService.getData(id);

		return ResponseEntity.ok(user);
	}

	@PostMapping
	public ResponseEntity<User> insertUserData(@RequestBody UserRequestDTO data) {

		User user = userService.create(data);

		/**
		 * TODO: Implements notification consumer
		 * When user is created, add notification at
		 * redis messager (listener)
		 */

		return ResponseEntity.ok(user);
	}

	@PutMapping
	public ResponseEntity<User> updateUserDAta(@RequestBody UserRequestDTO data) {

		User user = userService.update(data);

		return ResponseEntity.ok(user);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUserData(@PathVariable UUID id) {
		userService.delete(id);

		return ResponseEntity.ok("User Deleted");
	}

}
