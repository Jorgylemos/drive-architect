package backend.app.IdentityManager.infra.messaging;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import backend.app.IdentityManager.domain.events.UserRegister.UserRegisteredEvent;
import io.lettuce.core.api.StatefulRedisConnection;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class RedisEventDispatcher {

	private final StatefulRedisConnection<String, String> connection;
	private final ObjectMapper objectMapper;

	@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
	public void dispatch(Object event) {
		try {
			String msgJson = this.objectMapper.writeValueAsString(event);

			if (event instanceof UserRegisteredEvent) {
				connection.async().publish("identity.user", msgJson);
			}
		} catch (Exception e) {
			throw new RuntimeException("Failed to serialize or publish domain event to Redis", e);
		}
	}
}
