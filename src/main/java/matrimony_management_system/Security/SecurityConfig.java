package matrimony_management_system.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // 1. Disable CSRF (for stateless API)
            .csrf(csrf -> csrf.disable())

            // 2. Make the app stateless (no HTTP session)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // 3. Define URL‑based access rules
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/customer/registration",
                    "/customer/login",
                		"/state/saveState",
                		"/taluka/saveTaluka",
                		"/village/saveVillage",
                		"/district/saveDistrict",
                		"/consultancy/saveConsultancy"
                		
                ).permitAll()

                // All other requests must be authenticated
                .anyRequest().authenticated()
            );

        return http.build();
    }

}