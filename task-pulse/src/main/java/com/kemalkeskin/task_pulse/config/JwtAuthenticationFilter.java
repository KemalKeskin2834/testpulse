package com.kemalkeskin.task_pulse.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal( @NonNull HttpServletRequest request,
                                     @NonNull  HttpServletResponse response,
                                     @NonNull FilterChain filterChain) throws ServletException, IOException {

        final String autheader=request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        if(autheader==null || !autheader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }

       jwt=autheader.substring(7);

        userEmail=jwtService.extractUserName(jwt);

    }
}
