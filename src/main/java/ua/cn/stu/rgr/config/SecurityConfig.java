package ua.cn.stu.rgr.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;
import ua.cn.stu.rgr.service.UserService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserService userService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/css/**", "/js/**", "/error/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/olympiads/**", "/sports/**", "/athletes/**").hasRole("ADMIN")
                .requestMatchers("/olympiads/new", "/olympiads/*/edit", "/olympiads/*/delete").hasRole("ADMIN")
                .requestMatchers("/sports/new", "/sports/*/edit", "/sports/*/delete").hasRole("ADMIN")
                .requestMatchers("/athletes/new", "/athletes/*/edit", "/athletes/*/delete").hasRole("ADMIN")
                .anyRequest().authenticated()
                )
                .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
                )
                .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
                )
                .exceptionHandling(ex -> ex
                .accessDeniedPage("/error/403")
                )
                .userDetailsService(userService);

        return http.build();
    }
}
