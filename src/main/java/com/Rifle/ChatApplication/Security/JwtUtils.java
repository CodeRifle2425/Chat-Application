package com.Rifle.ChatApplication.Security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;


import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtils {

    private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);

    @Value("${spring.app.jwtSecret}")
    private String jwtSecret;

    @Value("${spring.app.jwtExpirationMs}")
    private Integer jwtExpirationMs;

    public String getJwtFromHeader(HttpServletRequest request){
        String bearertoken = request.getHeader("Authorization");
        logger.debug("Authorization Header: {}", bearertoken);
        if (bearertoken != null && bearertoken.startsWith("Bearer ")){
            return bearertoken.substring(7);
        }
        return null;
    }

    public String generateToken(UserDetails userDetails){

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date((new Date()).getTime() + jwtExpirationMs))
                .signWith(key())
                .compact();
    }

    public String generaterefreshToken(Map<String, Object> extraClaims, UserDetails userDetails){

        return Jwts.builder().claims(extraClaims)
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date((new Date()).getTime() + 604800000))
                .signWith(key())
                .compact();
    }

    public String getUserNameFromJwtToken(String token){
        return Jwts.parser()
                .verifyWith((SecretKey) key())
                .build().parseSignedClaims(token)
                .getPayload().getSubject();
    }

    private Key key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    public Boolean validateJwtToken(String authToken){
        try {
//            System.out.println("token Validate");
            Jwts.parser().verifyWith((SecretKey) key()).build().parseSignedClaims(authToken);
            return true;
        }
        catch (MalformedJwtException e){
            logger.error("Invalid JWT Token: {}", e.getMessage());
        }
        catch (ExpiredJwtException e){
            logger.error("JWT Token has been expired: {}", e.getMessage());
        }
        catch (UnsupportedJwtException e){
            logger.error("JWT Token is not Supported: {}", e.getMessage());
        }
        catch (IllegalArgumentException e){
            logger.error("JWT Claims string is empty: {}", e.getMessage());
        }
        return false;
    }

}
