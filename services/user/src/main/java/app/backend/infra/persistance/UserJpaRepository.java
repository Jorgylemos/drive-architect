package app.backend.infra.persistance;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import app.backend.domain.entities.user.User;
import app.backend.domain.entities.user.UserJpaRepositoryImpl;

public interface UserJpaRepository extends JpaRepository<User, UUID>, UserJpaRepositoryImpl {

}
