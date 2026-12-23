package com.edutech.progressive.config;
 
import com.edutech.progressive.jwt.JwtRequestFilter;
import com.edutech.progressive.service.impl.UserLoginServiceImpl;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpMethod;
 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
 
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
 
    @Autowired
    @Lazy
    private UserLoginServiceImpl userDetailsService;
 
    @Autowired
    private PasswordEncoder passwordEncoder;
 
    @Autowired
    @Lazy
    private JwtRequestFilter jwtRequestFilter;
 
    @Override
    protected void configure(AuthenticationManagerBuilder auth)
            throws Exception {
 
        auth.userDetailsService(userDetailsService)
            .passwordEncoder(passwordEncoder);
    }
 
    @Override
    protected void configure(HttpSecurity http)
            throws Exception {
 
        http.cors().and()
            .csrf().disable()
            .authorizeRequests()
 
            // Public endpoints
            .antMatchers("/auth/register", "/auth/login")
                .permitAll()
 
            // Authenticated users can view students
            .antMatchers(
                HttpMethod.GET,
                "/student",
                "/student/**"
            )
                .authenticated()
 
            // Student modifications
            .antMatchers("/student", "/student/**")
                .hasAnyAuthority("STUDENT", "ROLE_STUDENT")
 
            // Teacher creation
            .antMatchers(HttpMethod.POST, "/teacher")
                .hasAnyAuthority("TEACHER", "ROLE_TEACHER")
 
            // Other teacher operations
            .antMatchers("/teacher", "/teacher/**")
                .hasAnyAuthority("TEACHER", "ROLE_TEACHER")
 
            // Other endpoints require authentication
            .anyRequest()
                .authenticated()
 
            .and()
            .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS);
 
        http.addFilterBefore(
            jwtRequestFilter,
            UsernamePasswordAuthenticationFilter.class
        );
    }
 
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean()
            throws Exception {
 
        return super.authenticationManagerBean();
    }
}
 