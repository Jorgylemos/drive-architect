package backend.app.IdentityManager.infra.persistence;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import backend.app.IdentityManager.domain.user.User;

public interface UserJpaRepository extends JpaRepository<User, UUID> {
	@Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.displayName = :displayName")
	Boolean existsByUsername(@Param("displayName") String displayName);
}
