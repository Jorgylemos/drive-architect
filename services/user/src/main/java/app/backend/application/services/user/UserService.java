package app.backend.application.services.user;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import app.backend.domain.entities.user.User;
import app.backend.domain.entities.user.UserRequestDTO;
import app.backend.domain.entities.user.UserResponseDTO;
import app.backend.infra.mapper.UserMapper;
import app.backend.infra.persistance.UserJpaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceImpl {

	private final UserMapper mapper;
	private final UserJpaRepository repository;

	public User create(UserRequestDTO data) {
		boolean userAlreadyExists = (data.id() != null && repository.existsById(data.id())) ||
				Boolean.TRUE.equals(repository.existsByUsername(data.displayName()));

		System.out.println(userAlreadyExists);

		if (userAlreadyExists) {
			throw new IllegalStateException("User Already Exists");
		}

		User newUser = mapper.toEntity(data);

		repository.save(newUser);

		return newUser;
	}

	public User update(UserRequestDTO data) {
		Optional<User> user = repository.findById(data.id());

		if (!user.isPresent()) {
			throw new IllegalStateException("User Not Found");
		}

		User userUpdate = mapper.toEntity(data);

		repository.save(userUpdate);

		return userUpdate;
	}

	public void delete(UUID id) {
		Optional<User> user = repository.findById(id);

		if (!user.isPresent()) {
			throw new IllegalStateException("User Not Found");
		}

		repository.deleteById(id);
	}

	public UserResponseDTO getData(UUID id) {
		User user = repository.findById(id)
				.orElseThrow(() -> new IllegalStateException("User Not Found"));

		return mapper.toDto(user);
	}

	public List<UserResponseDTO> listAllUsers() {
		return repository.findAll()
				.stream()
				.map(user -> mapper.toDto(user))
				.toList();
	}
}
