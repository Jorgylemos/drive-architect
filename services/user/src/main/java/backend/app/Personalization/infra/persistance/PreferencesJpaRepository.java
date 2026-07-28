package backend.app.Personalization.infra.persistance;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import backend.app.Personalization.domain.preferences.Preferences;

public interface PreferencesJpaRepository extends JpaRepository<Preferences, UUID> {

}
