package backend.app.IdentityManager.domain.events;

// Evento de despache
public interface EventDispatcher {
	void dispatch(Object event);
}
