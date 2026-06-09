package backend.app.domain.folder.files;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Column;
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

enum Status {
	ACTIVE,
	PENDING,
	UPLOADED
};

@Entity
@Table(name = "files")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Files {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(name = "owner_id")
	private UUID onwerId;

	@Column(name = "folder_id")
	private UUID folderId;

	private String filename;
	private String mimeType;
	private Long size;
	private Date createdAt;

	@Enumerated(EnumType.STRING)
	private Status status;

	public void changeStatus(Status value) {
		this.status = value;
	}
}
