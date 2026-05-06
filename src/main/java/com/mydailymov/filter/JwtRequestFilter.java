package com.mydailymov.filter;

import com.mydailymov.security.JwtUtil;
import com.mydailymov.service.CustomUserDetailsService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.logging.Logger;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    private static final Logger logger =
            Logger.getLogger(JwtRequestFilter.class.getName());

    public JwtRequestFilter(
            CustomUserDetailsService userDetailsService,
            JwtUtil jwtUtil
    ) {
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain
    ) throws ServletException, IOException {

        String path = request.getServletPath();

        // 🔥 Excluir Swagger y endpoints públicos
        if (path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/swagger-resources")
                || path.startsWith("/webjars")
                || path.startsWith("/error")
                || path.startsWith("/auth")) {

            chain.doFilter(request, response);
            return;
        }

        try {

            final String authorizationHeader =
                    request.getHeader("Authorization");

            String token = null;
            String username = null;

            // Extraer token JWT
            if (authorizationHeader != null
                    && authorizationHeader.startsWith("Bearer ")) {

                token = authorizationHeader.substring(7);

                username = jwtUtil.extractUsername(token);
            }

            // Validar usuario autenticado
            if (username != null
                    && SecurityContextHolder.getContext()
                    .getAuthentication() == null) {

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(username);

                if (jwtUtil.validateToken(
                        token,
                        userDetails.getUsername()
                )) {

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    SecurityContextHolder.getContext()
                            .setAuthentication(authToken);

                    logger.info("User authenticated: " + username);
                }
            }

            chain.doFilter(request, response);

        } catch (ExpiredJwtException e) {

            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");

            response.getWriter().write("""
                    {
                      "error": "JWT token expired"
                    }
                    """);

        } catch (JwtException e) {

            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");

            response.getWriter().write("""
                    {
                      "error": "Invalid JWT token"
                    }
                    """);
        }
    }
}