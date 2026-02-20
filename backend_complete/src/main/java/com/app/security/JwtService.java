
package com.app.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.util.*; import java.security.Key;
@Service
public class JwtService {
 private final String secret="MySuperSecretKeyForJWT123456789012345";
 private Key getKey(){return Keys.hmacShaKeyFor(secret.getBytes());}
 public String generateToken(String username){return Jwts.builder().setSubject(username)
   .setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+3600000))
   .signWith(getKey(), SignatureAlgorithm.HS256).compact();}
 public String extractUsername(String token){return Jwts.parserBuilder().setSigningKey(getKey()).build()
   .parseClaimsJws(token).getBody().getSubject();}
}
