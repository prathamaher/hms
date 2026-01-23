/*
 * package com.hms.backend.security;
 * 
 * import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys; import
 * org.springframework.security.core.userdetails.UserDetails; import
 * org.springframework.stereotype.Service;
 * 
 * import java.security.Key; import java.util.*; import
 * java.util.function.Function;
 * 
 * @Service public class JwtService {
 * 
 * private final String SECRET =
 * "this_is_a_very_secret_key_for_jwt_generation_which_should_be_256bit";
 * private final long EXPIRATION = 1000 * 60 * 60 * 10; // 10 hours
 * 
 * private Key getSigningKey() { return Keys.hmacShaKeyFor(SECRET.getBytes()); }
 * 
 * public String extractUsername(String token) { return extractClaim(token,
 * Claims::getSubject); }
 * 
 * public <T> T extractClaim(String token, Function<Claims, T> resolver) {
 * Claims claims = extractAllClaims(token); return resolver.apply(claims); }
 * 
 * private Claims extractAllClaims(String token) { return Jwts.parserBuilder()
 * .setSigningKey(getSigningKey()) .build() .parseClaimsJws(token) .getBody(); }
 * 
 * public String generateToken(UserDetails userDetails) { return Jwts.builder()
 * .setSubject(userDetails.getUsername()) .setIssuedAt(new Date())
 * .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
 * .signWith(getSigningKey(), SignatureAlgorithm.HS256) .compact(); }
 * 
 * public boolean isTokenValid(String token, UserDetails userDetails) { String
 * username = extractUsername(token); return
 * (username.equals(userDetails.getUsername())) && !isTokenExpired(token); }
 * 
 * private boolean isTokenExpired(String token) { return extractClaim(token,
 * Claims::getExpiration).before(new Date()); } }
 */