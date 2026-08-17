package backend.app.IdentityManager.application.commands.RegisterUser;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import backend.app.IdentityManager.domain.repositories.UserRepository;
import backend.app.IdentityManager.domain.user.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterUserCommandHandler {

	private final UserRepository repository;

	private final ApplicationEventPublisher eventDispatcher;

	@Transactional
	public void handle(RegisterUserCommand command) {
		boolean userAlreadyExists = (command.id != null && repository.existsById(command.id))
				|| Boolean.TRUE.equals(repository.existsByUsername(command.displayName));

		if (userAlreadyExists) {
			throw new IllegalArgumentException("User Already Exists");
		}

		User newUser = User.register(
				command.id,
				command.fullName,
				command.displayName,
				command.avatarUrl,
				command.biography);

		repository.save(newUser);

		for (Object event : newUser.getDomainEvents()) {
			eventDispatcher.publishEvent(event);
		}

		newUser.clearEvents();
	}
}
