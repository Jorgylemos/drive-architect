package backend.app.IdentityManager.infra.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.resource.ClientResources;
import io.lettuce.core.resource.DefaultClientResources;

@Configuration
public class RedisConfig {

	@Value("${redis.hostname}")
	private String hostname;

	@Value("${redis.port}")
	private Integer port;

	@Bean(destroyMethod = "shutdown")
	ClientResources clientResources() {
		return DefaultClientResources.create();
	}

	@Bean(destroyMethod = "shutdown")
	RedisClient redisClient(ClientResources clientResources) {
		RedisURI redisURI = RedisURI.builder()
				.withHost(hostname)
				.withPort(port)
				.build();

		return RedisClient.create(clientResources, redisURI);
	}

	@Bean(destroyMethod = "close")
	StatefulRedisConnection<String, String> statefulRedisConnection(RedisClient redisClient) {
		return redisClient.connectPubSub();
	}

}
