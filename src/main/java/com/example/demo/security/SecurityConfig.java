package com.example.demo.security;


import com.example.demo.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity; // Bunu eklemekte fayda var
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Statik dosyaların HEPSİNE izin ver (images, js, css, webjars vb.)
                        // Bu satır sonsuz döngüyü kırmak için kritiktir:
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**", "/error").permitAll()
                        .requestMatchers("/login", "/register").permitAll()
                        .requestMatchers("/notes/**").hasRole("USER") // Sadece USER rolü olanlar girebilir
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login") // WebController'daki @GetMapping("/login") ile eşleşir
                        .loginProcessingUrl("/login") // Formun POST edileceği adres (default da budur ama garanti olsun)
                        .defaultSuccessUrl("/user/home", true) // Başarılı girişte buraya git
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout") // Çıkış yapılacak URL
                        .logoutSuccessUrl("/login?logout") // Çıkış başarılıysa gidilecek yer
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}