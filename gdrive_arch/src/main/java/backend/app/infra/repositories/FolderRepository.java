package backend.app.infra.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import backend.app.domain.folder.Folder;

public interface FolderRepository extends JpaRepository<Folder, UUID> {

	@Query("SELECT f FROM Folder f WHERE f.name = :name")
	Optional<Folder> findByName(@Param("name") String name);

	/*
	 * Verifica se existe uma outra pasta (f.id != :id)
	 * com o mesmo nome (f.name = :name)
	 * dentro do mesmo pai(f.parentId = parentId)
	 */
	@Query("SELECT COUNT(f) > 0 FROM Folder f WHERE f.name = :name AND f.parentId = :parentId AND f.id != :id")
	Boolean existsFolderByNameAndParentId(@Param("name") String name, @Param("parentId") UUID parentId,
			@Param("id") UUID id);

	@Query("SELECT COUNT(f) > 0 FROM Folder f WHERE f.name = :name AND f.parentId = :parentId")
	Boolean existsFolderByName(@Param("name") String name, @Param("parentId") UUID parentId);

	@Query("SELECT COUNT(f) > 0 FROM Folder f WHERE f.name = :name AND f.parentId is NULL AND f.ownerId = :ownerId")
	Boolean existeRootFolderByName(@Param("name") String name, @Param("parentId") UUID parentId, @Param("ownerId") UUID ownerId);

	@Query("SELECT f FROM Folder f WHERE f.parentId = :parentId")
	Optional<Folder> findByParentId(@Param("parentId") UUID parentId);
}
