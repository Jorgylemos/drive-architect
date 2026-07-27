package backend.app.IdentityManager.application.commands.RegisterUser;

import org.springframework.stereotype.Service;

import backend.app.IdentityManager.domain.repositories.UserRepository;
import backend.app.IdentityManager.domain.user.User;
import backend.app.IdentityManager.infra.mapper.UserMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterUserCommandHandler {
	private final UserRepository repository;
	private final UserMapper mapper;

	public void handle(RegisterUserCommand command) {
		boolean userAlreadyExists = (command.id != null && repository.existsById(command.id))
				|| Boolean.TRUE.equals(repository.existsByUsername(command.displayName));

		if (userAlreadyExists) {
			throw new IllegalArgumentException("User Already Exists");
		}

		User newUser = mapper.toEntity(command);

		repository.save(newUser);
	}
}
