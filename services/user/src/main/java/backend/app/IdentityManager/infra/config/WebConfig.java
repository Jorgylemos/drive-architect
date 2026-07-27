package backend.app.IdentityManager.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.header.writers.XXssProtectionHeaderWriter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter.ReferrerPolicy;

@Configuration
@EnableWebSecurity(debug = true)
public class WebConfig {

	@Bean
	Customizer<HeadersConfigurer<HttpSecurity>> headersConfiguration() {

		return headers -> {
			headers.contentSecurityPolicy(csp -> csp.policyDirectives("font-src 'self', style-src 'self'"));
			headers.referrerPolicy((referrer) -> referrer.policy(ReferrerPolicy.NO_REFERRER));
			headers.httpStrictTransportSecurity(hsts -> hsts.includeSubDomains(true)
					.preload(true)
					.maxAgeInSeconds(31536000));
			headers.frameOptions((frameOptions) -> frameOptions.sameOrigin());
			headers.xssProtection((xss) -> xss.headerValue(XXssProtectionHeaderWriter.HeaderValue.ENABLED_MODE_BLOCK));
		};

	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable());
		http.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
		http.headers(this.headersConfiguration());

		return http.build();
	}
}
