package com.nour.series.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

public class JWTAuthorizationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Si la requête est pour l'API, on laisse passer sans vérifier le JWT
        // la sécurité sera gérée par SecurityConfig (permitAll)
        if (request.getRequestURI().contains("/api/")) {
            filterChain.doFilter(request, response);
            return;
        }

        String jwt = request.getHeader("Authorization");

        if (jwt == null || !jwt.startsWith(SecParams.PREFIX)) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(SecParams.SECRET)).build();
            
            // enlever le préfixe Bearer du jwt
            jwt = jwt.substring(SecParams.PREFIX.length());
            
            DecodedJWT decodedJWT = verifier.verify(jwt);
            String username = decodedJWT.getSubject();
            List<String> roles = decodedJWT.getClaims().get("roles").asList(String.class);

            System.out.println("User: " + username + " Roles: " + roles);

            Collection<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
            for (String r : roles)
                authorities.add(new SimpleGrantedAuthority(r));

            UsernamePasswordAuthenticationToken authenticatedUser = 
                new UsernamePasswordAuthenticationToken(username, null, authorities);
            
            SecurityContextHolder.getContext().setAuthentication(authenticatedUser);
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            System.err.println("JWT Verification failed: " + e.getMessage());
            // Si la vérification échoue (ex: token expiré), on continue la chaîne
            // sans authentifier l'utilisateur. Spring Security gérera l'accès
            // selon la configuration permitAll() ou authenticated().
            filterChain.doFilter(request, response);
        }
    }
}
