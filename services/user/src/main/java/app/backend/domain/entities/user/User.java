package app.backend.domain.entities.user;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

	public enum Status {
		ACTIVE,
		DEACTIVATED,
		SUSPENDED
	};

	@Id
	private UUID id;

	@NotBlank(message = "Nome completo é obrigatório")
	private String fullName;

	@NotBlank(message = "Nome de exibição é obrigatório")
	private String displayName;

	private String avatarUrl;

	private String biography;

	@Enumerated(EnumType.STRING)
	private Status status;

	@Column(name = "created_at", nullable = false, updatable = false)
	@CreationTimestamp
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false, updatable = true)
	@CreationTimestamp
	private LocalDateTime updatedAt;
}
