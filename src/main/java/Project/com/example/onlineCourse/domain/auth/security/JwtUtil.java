package Project.com.example.onlineCourse.domain.auth.security;

import Project.com.example.onlineCourse.domain.entity.UserRole;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtUtil {

  @Value("${jwt.secret}")
  private String secretKey;

  @Value("${jwt.expirationTime}")
  private long expirationTime;

  public String generateToken(String username, List<UserRole> userRoles) {
    List<String> roleNames = userRoles.stream()
            .map(ur -> ur.getRole().getName())
            .collect(Collectors.toList());

    return Jwts.builder()
            .setSubject(username)
            .claim("roles", roleNames)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
            .signWith(SignatureAlgorithm.HS256, secretKey)
            .compact();
  }

  public String getUsernameFromToken(String token) {
    return Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
  }

  public boolean validateToken(String token) {
    try {
      Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token);
      return true;
    } catch (JwtException | IllegalArgumentException e) {
      return false; // Token is invalid or expired
    }
  }

  public long getRemainingMillis(String token) {
    Claims claims = Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .getBody();
    Date expiration = claims.getExpiration();
    return expiration.getTime() - System.currentTimeMillis();
  }

}
