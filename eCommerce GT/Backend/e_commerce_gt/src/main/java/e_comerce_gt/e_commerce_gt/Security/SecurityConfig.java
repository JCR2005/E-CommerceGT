package e_comerce_gt.e_commerce_gt.Security;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
/**
 * Configuración de seguridad de la aplicación basada en Spring Security.
 * <p>
 * Define el filtro JWT, la política de sesión (stateless), las reglas de
 * autorización y la configuración CORS utilizada por el frontend.
 *
 * Esta clase expone beans reutilizables (SecurityFilterChain,
 * CorsConfigurationSource y PasswordEncoder) que son consumidos por el
 * framework al arrancar la aplicación.
 *
 * @author Carlos Rodriguez
 */
public class SecurityConfig {

    @Autowired
    private JwtRequestFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/auth/login").permitAll()
                .requestMatchers("/auth/signup").permitAll()
                .requestMatchers("/users").hasAuthority("administrador")
                .requestMatchers("/cliente**").hasAuthority("cliente")
                .requestMatchers("/moderador**").hasAuthority("moderador")
                .requestMatchers("/administration/**").hasAuthority("administrador")
                .anyRequest().authenticated()
                );

        return http.build();
    }

    /**
     * Bean que configura CORS para permitir peticiones desde el cliente (por
     * defecto se habilita http://localhost:4200). Ajusta orígenes, métodos y
     * headers permitidos.
     *
     * @return CorsConfigurationSource con la configuración deseada
     */
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("http://localhost:4200"));

        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "Cache-Control"));

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    /**
     * PasswordEncoder basado en BCrypt. Usado para hashear contraseñas y
     * comparar credenciales de forma segura.
     *
     * @return instancia de PasswordEncoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
