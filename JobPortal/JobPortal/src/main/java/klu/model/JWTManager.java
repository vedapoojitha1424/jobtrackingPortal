package klu.model;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTManager {
    private static final String SEC_KEY = "ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMNOPQRSTUVWXYZ"; // At least 32 bytes
    private final SecretKey key = Keys.hmacShaKeyFor(SEC_KEY.getBytes());

    public String generateToken(String email) {
        Map<String, String> data = new HashMap<>();
        data.put("email", email);
        return Jwts.builder()
                .setClaims(data)
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime() + 86400000)) // 1 day expiry
                .signWith(key)
                .compact();
    }
    
    public String validateToken( String token)
    {
    	Claims claims = Jwts.parserBuilder()
    						.setSigningKey(key)
    						.build()
    						.parseClaimsJws(token)
    						.getBody();
    	Date expiry = claims.getExpiration();
    	if(expiry == null || expiry.before(new Date()))
    		return "401";
    	return claims.get("email", String.class);
    	
    }
}