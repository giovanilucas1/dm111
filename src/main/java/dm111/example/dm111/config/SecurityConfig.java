package dm111.example.dm111.config;

import dm111.example.dm111.security.JwtAuthFilter;
import dm111.example.dm111.security.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

  private final JwtService jwt;
  public SecurityConfig(JwtService jwt) { this.jwt = jwt; }

  @Bean
  BCryptPasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
      .csrf(csrf -> csrf.disable())
      .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .authorizeHttpRequests(auth -> auth
        // health/ping e auth públicas
        .requestMatchers("/ping", "/auth/**", "/h2/**").permitAll()

        // páginas e assets estáticos
        .requestMatchers(
          "/", "/index.html",
          "/login.html", "/register.html",
          "/restaurants.html", "/promotions.html",
          "/js/**", "/css/**", "/images/**", "/img/**",
          "/favicon.ico", "/webjars/**"
        ).permitAll()

        // preflight CORS (se precisar)
        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

        // todo o resto precisa de auth
        .anyRequest().authenticated()
      )
      // H2 console
      .headers(h -> h.frameOptions(f -> f.disable()))
      // Filtro JWT antes do UsernamePasswordAuthenticationFilter
      .addFilterBefore(new JwtAuthFilter(jwt), UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }
}
