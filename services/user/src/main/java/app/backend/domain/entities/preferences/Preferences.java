package app.backend.domain.entities.preferences;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "/preferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Preferences {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private String language;
	private String theme;
	private UUID userId;
}
