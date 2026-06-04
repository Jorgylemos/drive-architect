package backend.app.domain.folder.files;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

enum Status {
	ACTIVE,
	PENDING,
	INACTIVE,
	COMPLETED
};

@Entity
@Table(name = "files")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Files {
	@Id
	@GeneratedValue
	UUID id;

	@ManyToOne
	UUID onwerId;

	@ManyToOne
	UUID folderId;

	String filename;
	String mimeType;
	Long size;
	Date createdAt;
	Status status;
}
