package app.backend.domain.entities.user.subscriptions;

import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
// @Entity
// @Table(name = "/subscriptions")
@NoArgsConstructor
@AllArgsConstructor
public class Subscriptions {

	public enum SubscriptionStatus {
		active,
		past_due,
		canceled,
		trialing
	}

	// @Id
	// @GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private SubscriptionStatus status;
	private BigInteger storageQuota;
	private BigInteger storageUsedBytes;
	private String planName;
	private UUID planId;
	private UUID userId;
	private Date startAt;
	private Date endAt;
}
