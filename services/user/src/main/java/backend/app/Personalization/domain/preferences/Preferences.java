package backend.app.Personalization.domain.preferences;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonValue;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "preferences")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Preferences {

	public enum Themes {
		Dark("dark"),
		Light("light");

		private String value;

		Themes(String value) {
			this.value = value;
		}

		@JsonValue
		public String getValue() {
			return value;
		}
	}

	public enum Languages {
		PtBR("pt-BR"),
		EnUS("en-US");

		private String value;

		Languages(String value) {
			this.value = value;
		}

		@JsonValue
		public String getValue() {
			return value;
		}
	}

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Enumerated(EnumType.STRING)
	private Languages language;

	@Enumerated(EnumType.STRING)
	private Themes theme;

	private UUID userId;
}
