package com.clean.tcc.config.constants;

public class SecurityConstants {

    // @Value("${security.jwt.secret}")
    public static final String SECRET = "SecretKeyToGenJWTs"; // pegar do application.yml
    public static final String TOKEN_PREFIX_BEARER = "Bearer ";
    public static final String HEADER_STRING_AUTHORIZATION = "Authorization";
}
