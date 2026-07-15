package app.backend.domain.entities.user;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserJpaRepositoryImpl {
	@Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.displayName = :displayName")
	Boolean existsByUsername(@Param("displayName") String displayName);
}
