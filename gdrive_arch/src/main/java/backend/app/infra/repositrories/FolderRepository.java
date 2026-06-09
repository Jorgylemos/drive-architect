package backend.app.infra.repositrories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import backend.app.domain.folder.Folder;

public interface FolderRepository extends JpaRepository<Folder, UUID> {

	@Query("SELECT f FROM Folder f WHERE f.name = :name")
	Optional<Folder> findByName(@Param("name") String name);

}
