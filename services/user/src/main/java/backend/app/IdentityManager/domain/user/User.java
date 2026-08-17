package backend.app.IdentityManager.domain.user;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonValue;

import backend.app.IdentityManager.domain.events.UserRegister.UserRegisteredEvent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
		Active("active"),
		Deactivated("deactivated"),
		Suspended("suspended");

		private final String value;

		Status(String value) {
			this.value = value;
		}

		@JsonValue
		public String getValue() {
			return value;
		}
	};

	@Id
	private UUID id;

	private String fullName;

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

	@Transient // Para o JPA ignorar esta propriedade
	private List<Object> domainEvents = new ArrayList<>();

	public void addDomainEvent(Object event) {
		this.domainEvents.add(event);
	}

	public List<Object> getDomainEvents() {
		return this.domainEvents;
	}

	public void clearEvents() {
		this.domainEvents.clear();
	}

	public static User register(
			UUID id,
			String fullName,
			String displayName,
			String avatarUrl,
			String biography) {

		User user = new User();
		user.setId(id);
		user.setFullName(fullName);
		user.setDisplayName(displayName);
		user.setAvatarUrl(avatarUrl);
		user.setBiography(biography);
		user.setStatus(Status.Active);

		user.addDomainEvent(new UserRegisteredEvent(id, fullName));

		return user;
	}
}
