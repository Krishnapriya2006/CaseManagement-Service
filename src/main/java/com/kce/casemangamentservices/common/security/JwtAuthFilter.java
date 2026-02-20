package com.kce.casemangamentservices.common.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println(">>> URI: " + request.getRequestURI());

        String header = request.getHeader("Authorization");
        System.out.println(">>> Authorization header: " + header);

        if (header == null || !header.startsWith("Bearer ")) {
            System.out.println(">>> No Bearer token found");
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7).trim();

        boolean valid = jwtUtil.isTokenValid(token);
        System.out.println(">>> Token valid: " + valid);

        if (!valid) {
            SecurityContextHolder.clearContext();
            filterChain.doFilter(request, response);
            return;
        }

        if (SecurityContextHolder.getContext().getAuthentication() == null) {

            String email = jwtUtil.extractEmail(token);
            String roleRaw = jwtUtil.extractRole(token);

            System.out.println(">>> Extracted email: " + email);
            System.out.println(">>> Extracted role (raw): " + roleRaw);

            if (email != null && roleRaw != null) {

                // ✅ Normalize role string (trim + uppercase)
                String normalized = roleRaw.trim().toUpperCase();

                // ✅ Support "CLERK" or "ROLE_CLERK"
                // ✅ Also supports "CLERK,JUDGE" if ever needed
                String[] parts = normalized.split("[,\\s]+");

                List<SimpleGrantedAuthority> authorities = new ArrayList<>();
                for (String r : parts) {
                    if (r == null || r.isBlank()) continue;

                    String authority = r.startsWith("ROLE_") ? r : "ROLE_" + r;
                    authorities.add(new SimpleGrantedAuthority(authority));
                }

                System.out.println(">>> Setting authorities: " + authorities);

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                authorities
                        );

                SecurityContextHolder.getContext().setAuthentication(authentication);
            } else {
                System.out.println(">>> email or role is NULL, auth NOT set");
            }
        }

        filterChain.doFilter(request, response);
    }
}
