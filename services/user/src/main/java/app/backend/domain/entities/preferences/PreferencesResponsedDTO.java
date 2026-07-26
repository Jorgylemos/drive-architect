package app.backend.domain.entities.preferences;

import java.util.UUID;

public record PreferencesResponsedDTO(
		UUID id,
		String language,
		String theme,
		UUID userId) {

}
