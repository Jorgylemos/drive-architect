package app.backend.application.services.user;

import java.util.List;
import java.util.UUID;

import app.backend.domain.entities.user.User;
import app.backend.domain.entities.user.UserRequestDTO;
import app.backend.domain.entities.user.UserResponseDTO;

/**
 * Current:
 * 1. User can perform any action
 *
 * TODO:
 * 1. Add extra security for delete
 * 2. User can't perform that action if not have permission
 */
public interface UserServiceImpl {
	public User create(UserRequestDTO data);

	public User update(UserRequestDTO data);

	public void delete(UUID id);

	public UserResponseDTO getData(UUID id);

	// Don't use in production, just test
	public List<UserResponseDTO> listAllUsers();
}
