package com.example.documentvault.security;

import com.example.documentvault.repositories.UserRepostory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    public UserDetailsService userDetails(UserRepostory userRepostory)  {
        return username -> {
            UserDetails user =  userRepostory.findUserByUsername(username);
            if(user == null) {
                throw new UsernameNotFoundException("element non trouvé");
            }else return user;
        };
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http.authorizeHttpRequests(
                auth -> {
                    auth.requestMatchers("/user","/user/**").
                            access(new WebExpressionAuthorizationManager("hasRole('USER')"))
                            .requestMatchers("/","/**").permitAll();

                }
        ).formLogin(form ->{
            form.loginPage("/login")
                    .permitAll()
                    .defaultSuccessUrl("/home");

        }).exceptionHandling(
                exc ->{
                    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                    String value = (auth == null)?"null":auth.getAuthorities().toString() + "Authorities";
                    System.out.println(value);
                    exc.authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint("/login"))
                            .accessDeniedPage("/403");
                }
        ).build();


    }


}
