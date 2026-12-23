package com.edutech.progressive.jwt;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import org.springframework.stereotype.Component;

import org.springframework.web.filter.OncePerRequestFilter;
 
import io.jsonwebtoken.JwtException;
 
import javax.servlet.FilterChain;

import javax.servlet.ServletException;

import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpServletResponse;
 
import java.io.IOException;
 
@Component

public class JwtRequestFilter extends OncePerRequestFilter {
 
    @Autowired

    private UserDetailsService userDetailsService;
 
    @Autowired

    private JwtUtil jwtUtil;
 
    @Override

    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain)

            throws ServletException, IOException {
 
        String header = request.getHeader("Authorization");

        System.out.println("Request URI: " + request.getRequestURI());
 
System.out.println("Authorization header present: "

        + (header != null));
 
System.out.println("Current authentication: "

        + SecurityContextHolder.getContext().getAuthentication());
 
        if (header != null && header.startsWith("Bearer ")) {
 
            String token = header.substring(7);
 
            try {
 
                String username = jwtUtil.extractUsername(token);
 
                if (username != null &&

                        SecurityContextHolder.getContext()

                                .getAuthentication() == null) {
 
                    UserDetails userDetails =

                            userDetailsService.loadUserByUsername(username);
 
                    if (jwtUtil.validateToken(token, userDetails)) {
 
                        // Temporary debugging

                        System.out.println(

                            "JWT user: " + userDetails.getUsername()

                        );
 
                        System.out.println(

                            "JWT user authorities: "

                            + userDetails.getAuthorities()

                        );
 
                        UsernamePasswordAuthenticationToken authentication =

                                new UsernamePasswordAuthenticationToken(

                                        userDetails,

                                        null,

                                        userDetails.getAuthorities()

                                );
 
                        authentication.setDetails(

                                new WebAuthenticationDetailsSource()

                                        .buildDetails(request)

                        );
 
                        SecurityContextHolder.getContext()

                                .setAuthentication(authentication);

                    }

                }
 
            } catch (JwtException |

                     IllegalArgumentException |

                     UsernameNotFoundException e) {
 
                SecurityContextHolder.clearContext();

            }

        }
 
        filterChain.doFilter(request, response);

    }

}
 