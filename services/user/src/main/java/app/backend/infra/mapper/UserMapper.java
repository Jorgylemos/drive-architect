package app.backend.infra.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import app.backend.domain.entities.user.User;
import app.backend.domain.entities.user.UserRequestDTO;
import app.backend.domain.entities.user.UserResponseDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
	@Mappings({
			@Mapping(target = "id", source = "id"),
			@Mapping(target = "fullName", source = "fullName"),
			@Mapping(target = "displayName", source = "displayName"),
			@Mapping(target = "avatarUrl", source = "avatarUrl"),
			@Mapping(target = "biography", source = "biography"),
			@Mapping(target = "status", source = "status"),
	})

	User toEntity(UserRequestDTO data);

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

	UserResponseDTO toDto(User dto);
}
