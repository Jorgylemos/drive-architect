package app.backend.domain.entities.user;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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

	public enum UserStatus {
		active,
		deactivated,
		suspended
	}

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@NotBlank(message = "Nome completo é obrigatório")
	private String fullName;

	@NotBlank(message = "Nome de exibição é obrigatório")
	private String displayName;

	private String avatarUrl;

	private String biography;

	@NotBlank(message = "Status undefined, try again")
	private UserStatus status;

	private Date createdAt;

	private Date updatedAt;
}
