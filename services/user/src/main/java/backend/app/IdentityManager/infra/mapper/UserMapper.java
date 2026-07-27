package backend.app.IdentityManager.infra.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import backend.app.IdentityManager.application.commands.RegisterUser.RegisterUserCommand;
import backend.app.IdentityManager.domain.user.User;
import backend.app.IdentityManager.presentation.DTOs.UserResponseDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
	@Mappings({
			@Mapping(target = "id", source = "id"),
			@Mapping(target = "fullName", source = "fullName"),
			@Mapping(target = "displayName", source = "displayName"),
			@Mapping(target = "avatarUrl", source = "avatarUrl"),
			@Mapping(target = "biography", source = "biography"),
			@Mapping(target = "status", constant = "Active"),
			@Mapping(target = "createdAt", ignore = true),
			@Mapping(target = "updatedAt", ignore = true),
	})

	User toEntity(RegisterUserCommand data);

	@Mappings({
			@Mapping(target = "id", source = "id"),
			@Mapping(target = "fullName", source = "fullName"),
			@Mapping(target = "displayName", source = "displayName"),
			@Mapping(target = "avatarUrl", source = "avatarUrl"),
			@Mapping(target = "biography", source = "biography"),
			@Mapping(target = "status", source = "status"),
			@Mapping(target = "createdAt", source = "createdAt"),
			@Mapping(target = "updatedAt", source = "updatedAt"),
	})

	UserResponseDTO toDto(User entity);
}
