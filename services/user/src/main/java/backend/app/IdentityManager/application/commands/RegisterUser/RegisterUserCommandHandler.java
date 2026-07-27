package backend.app.IdentityManager.application.commands.RegisterUser;

import org.springframework.stereotype.Service;

import backend.app.IdentityManager.domain.events.EventDispatcher;
import backend.app.IdentityManager.domain.events.UserRegister.UserRegisteredEvent;
import backend.app.IdentityManager.domain.repositories.UserRepository;
import backend.app.IdentityManager.domain.user.User;
import backend.app.IdentityManager.infra.mapper.UserMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterUserCommandHandler {

	private final UserRepository repository;
	private final UserMapper mapper;

	private final EventDispatcher eventDispatcher;

	public void handle(RegisterUserCommand command) {
		boolean userAlreadyExists = (command.id != null && repository.existsById(command.id))
				|| Boolean.TRUE.equals(repository.existsByUsername(command.displayName));

		if (userAlreadyExists) {
			throw new IllegalArgumentException("User Already Exists");
		}

		User newUser = mapper.toEntity(command);

		newUser.addDomainEvent(new UserRegisteredEvent(newUser.getId(), newUser.getFullName()));

		// repository.save(newUser);

		for (Object event : newUser.getDomainEvents()) {
			eventDispatcher.dispatch(event);
		}

		newUser.clearEvents();
	}
}
