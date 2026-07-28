package backend.app.Personalization.application.commands.CreatePreferences;

import java.util.UUID;

import backend.app.Personalization.domain.preferences.Preferences.Languages;
import backend.app.Personalization.domain.preferences.Preferences.Themes;

public class CreatePreferencesCommand {
	public final UUID id;
	public final Languages languages;
	public final Themes themes;
	public final UUID userId;

	public CreatePreferencesCommand(UUID id, Languages languages, Themes themes, UUID userId) {
		this.id = id;
		this.languages = languages;
		this.themes = themes;
		this.userId = userId;
	}
}
