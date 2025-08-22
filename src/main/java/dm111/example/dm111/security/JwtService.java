package dm111.example.dm111.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Component
public class JwtService {
  private final SecretKey key;
  private final String issuer;

  public JwtService(@Value("${app.jwt.shared-secret:dev-secret-change-me}") String secret,
                    @Value("${app.jwt.issuer:dm111}") String issuer) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.issuer = issuer;
  }

  public String generate(String subject, Map<String,Object> claims, long ttlSeconds){
    Instant now = Instant.now();
    return Jwts.builder()
        .setIssuer(issuer).setSubject(subject)
        .addClaims(claims)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public Jws<Claims> parse(String jwt){
    return Jwts.parserBuilder()
        .requireIssuer(issuer)
        .setSigningKey(key)
        .build()
        .parseClaimsJws(jwt);
  }
}
