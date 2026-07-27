package backend.app.IdentityManager.domain.events.UserRegister;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserCreatedEvent {
	public final UUID id;
	public final String fullName;
	public final LocalDateTime ocurredOn;

	public UserCreatedEvent(UUID id, String fullName, LocalDateTime ocurredOn) {
		this.id = id;
		this.fullName = fullName;
		this.ocurredOn = ocurredOn;
	}
}
