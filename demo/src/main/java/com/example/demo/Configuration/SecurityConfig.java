package com.example.demo.Configuration;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;
    private final JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager( AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }

@Bean
public DaoAuthenticationProvider authenticationProvider() {

    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(customUserDetailsService);

    authProvider.setPasswordEncoder(passwordEncoder());

    return authProvider;
}

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

         http .csrf(csrf -> csrf.disable())

     .sessionManagement(session ->  session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth

                    .requestMatchers(
                            "/","/courses3","/courses2",
                            "/login",
                            "/register",
                             "/authenticate",
                             "/forgot-password",
                            "/reset-password",
                            "/css/**",
                            "/js/**",
                            "/images/**"
                    ).permitAll()

                    .requestMatchers(
                       "/v3/api-docs/**",
                        "/swagger-ui/**",
                        "/swagger-ui.html"
                    ).permitAll()

                    // http://localhost:8080/swagger-ui/index.html

                    .requestMatchers("/admin/**").hasRole("ADMIN")
                    .requestMatchers("/instructor/**").hasRole("INSTRUCTOR")
                    .requestMatchers("/student/**").hasRole("STUDENT")

                    .anyRequest().authenticated())

                    .authenticationProvider(authenticationProvider())
                     .formLogin(form -> form.disable())
                     .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("jwt")
                        .permitAll());
                    //  .logout(logout -> logout.disable());

                     http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class );

                     return http.build();
}

}


