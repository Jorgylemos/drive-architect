package backend.app.infra.repositrories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import backend.app.domain.folder.files.Files;

public interface FilesRepository extends JpaRepository<Files, UUID> {
	@Query("SELECT COUNT(f) > 0 FROM Files f WHERE f.filename = :filename AND f.folderId = :folderId")
	Boolean existsFilesByFilenameAndFolderId(@Param("filename") String filename, @Param("folderId") UUID folderId);
}
