package backend.app.IdentityManager.domain.repositories;

import java.util.Optional;
import java.util.UUID;

import backend.app.IdentityManager.domain.user.User;

public interface UserRepository {
	void save(User user);

	boolean existsByUsername(String username);

	boolean existsById(UUID id);

	Optional<User> findById(UUID id);
}
