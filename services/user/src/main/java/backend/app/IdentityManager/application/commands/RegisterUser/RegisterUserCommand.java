package backend.app.IdentityManager.application.commands.RegisterUser;

import java.util.UUID;

public class RegisterUserCommand {
	public final UUID id;
	public final String fullName;
	public final String displayName;
	public final String avatarUrl;
	public final String biography;

	public RegisterUserCommand(UUID id, String fullName, String displayName, String avatarUrl, String biography) {
		this.id = id;
		this.fullName = fullName;
		this.displayName = displayName;
		this.avatarUrl = avatarUrl;
		this.biography = biography;
	}
}
