package backend.app.Personalization.infra.persistance;

import org.springframework.stereotype.Component;

import backend.app.Personalization.domain.preferences.Preferences;
import backend.app.Personalization.domain.repositories.PreferencesRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PreferencesRepositoryImpl implements PreferencesRepository {
	private final PreferencesJpaRepository repository;

	@Override
	public void save(Preferences preferences) {
		repository.save(preferences);
	}
}
