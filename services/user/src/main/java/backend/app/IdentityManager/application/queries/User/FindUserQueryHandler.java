package backend.app.IdentityManager.application.queries.User;

import java.util.UUID;

import org.springframework.stereotype.Service;

import backend.app.IdentityManager.domain.repositories.UserRepository;
import backend.app.IdentityManager.infra.mapper.UserMapper;
import backend.app.IdentityManager.presentation.DTOs.UserResponseDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FindUserQueryHandler {

	private final UserRepository repository;
	private final UserMapper mapper;

	public UserResponseDTO handle(UUID id) {
		var user = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("User Not Found"));

		return mapper.toDto(user);
	}

}
