package com.aline.tcc.config.filter;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JWTAuthorizationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer")) {
            filterChain.doFilter(request, response); // No caso de estar tentando acessar um recursos 'desprotegido' não terá o Bearer. Assim continua a exucução. E Também pois JWTAuthorizationFilter é o último filtro no filterChain, a operação que o usuário quer será chamada 
            return;
        }

        String token = header.replace("Bearer", "");

        String user = JWT.require(Algorithm.HMAC256("chaveSecreta"))
                .build()
                .verify(token) //WTAuthorizationFilter.java:32
                .getSubject();

        Authentication authentication = new UsernamePasswordAuthenticationToken(user, null, null); // Importante notar que se utilizarmos o construtor apenas com nome e credentials, teremos um nullpointerexception porque o authentication.setAuthenticated seré definido como false.
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }
}
