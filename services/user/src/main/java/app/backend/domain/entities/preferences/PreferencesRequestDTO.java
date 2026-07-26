package app.backend.domain.entities.preferences;

import java.util.UUID;

public record PreferencesRequestDTO(
		String language,
		String theme,
		UUID userId) {

}
