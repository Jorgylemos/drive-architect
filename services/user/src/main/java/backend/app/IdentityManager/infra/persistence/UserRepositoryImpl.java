package backend.app.IdentityManager.infra.persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;
import backend.app.IdentityManager.domain.repositories.UserRepository;
import backend.app.IdentityManager.domain.user.User;

@Component
public class UserRepositoryImpl implements UserRepository {
	private final UserJpaRepository jpaRepository;

	public UserRepositoryImpl(UserJpaRepository jpaRepository) {
		this.jpaRepository = jpaRepository;
	}

	@Override
	public void save(User user) {
		jpaRepository.save(user);
	}

	@Override
	public boolean existsByUsername(String username) {
		return jpaRepository.existsByUsername(username);
	}

	@Override
	public boolean existsById(UUID id) {
		return jpaRepository.existsById(id);
	}

	@Override
	public Optional<User> findById(UUID id) {
		return jpaRepository.findById(id);
	}
}
