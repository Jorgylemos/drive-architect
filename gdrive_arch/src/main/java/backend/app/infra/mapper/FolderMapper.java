package backend.app.infra.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import backend.app.domain.folder.Folder;
import backend.app.domain.folder.FolderRequestDTO;

@Mapper(componentModel = "spring")
public interface FolderMapper {

	@Mappings({
			@Mapping(target = "id", ignore = true),
			@Mapping(target = "name", source = "name"),
			@Mapping(target = "ownerId", ignore = true),
			@Mapping(target = "parentId", ignore = true)
	})
	Folder toEntity(FolderRequestDTO dto);

	@Mappings({
			@Mapping(target = "name", source = "name")
	})

	FolderRequestDTO toDto(Folder folder);
}
