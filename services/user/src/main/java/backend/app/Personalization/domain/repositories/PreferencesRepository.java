package backend.app.Personalization.domain.repositories;

import backend.app.Personalization.domain.preferences.Preferences;

public interface PreferencesRepository {
	void save(Preferences preferences);
}
