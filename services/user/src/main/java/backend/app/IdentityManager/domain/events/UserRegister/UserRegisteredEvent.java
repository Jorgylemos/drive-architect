package backend.app.IdentityManager.domain.events.UserRegister;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserRegisteredEvent(
		UUID id,
		String fullName,
		LocalDateTime ocurredOn) {

	public UserRegisteredEvent(UUID id, String fullName) {
		this(id, fullName, LocalDateTime.now());
	}
}
