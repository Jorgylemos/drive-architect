package backend.app.infra.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import backend.app.domain.folder.files.Files;
import backend.app.domain.folder.files.FilesRequestDTO;
import backend.app.domain.folder.files.FilesResponseDTO;

@Mapper(componentModel = "spring")
public interface FilesMapper {

	@Mappings({
			@Mapping(target = "id", ignore = true),
			@Mapping(target = "ownerId", source = "ownerId"),
			@Mapping(target = "folderId", source = "folderId"),
			@Mapping(target = "filename", source = "filename"),
			@Mapping(target = "mimeType", source = "mimeType"),
			@Mapping(target = "size", source = "size"),
			@Mapping(target = "status", source = "status")
	})

	Files toEntiy(FilesRequestDTO dto);

	@Mappings({
			@Mapping(target = "id", source = "id"),
			@Mapping(target = "ownerId", source = "ownerId"),
			@Mapping(target = "folderId", source = "folderId"),
			@Mapping(target = "filename", source = "filename"),
			@Mapping(target = "mimeType", source = "mimeType"),
			@Mapping(target = "size", source = "size"),
			@Mapping(target = "createdAt", source = "createdAt"),
			@Mapping(target = "status", source = "status")

	})

	FilesResponseDTO toDto(Files entity);

}
