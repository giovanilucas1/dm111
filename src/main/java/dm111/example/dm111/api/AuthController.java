package dm111.example.dm111.api;

import dm111.example.dm111.domain.UserEntity;
import dm111.example.dm111.security.JwtService;
import dm111.example.dm111.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final UserService users;
  private final JwtService jwt;
  private final BCryptPasswordEncoder encoder;
  private final long ttl;

  public AuthController(UserService users, JwtService jwt, BCryptPasswordEncoder encoder,
                        @Value("${app.jwt.ttl-seconds:3600}") long ttl) {
    this.users = users; this.jwt = jwt; this.encoder = encoder; this.ttl = ttl;
  }

  @PostMapping("/register")
  public ResponseEntity<Long> register(@RequestBody Map<String,Object> body){
    // name, email, password (e opcional preferredCategories)
    var req = new dm111.example.dm111.dto.UserRequest();
    req.setName((String) body.get("name"));
    req.setEmail((String) body.get("email"));
    req.setPassword((String) body.get("password"));
    req.setPreferredCategories((java.util.List<String>) body.getOrDefault("preferredCategories", java.util.List.of()));
    return ResponseEntity.ok(users.create(req));
  }

  @PostMapping("/login")
  public ResponseEntity<Map<String,String>> login(@RequestBody Map<String,String> body){
    String email = body.get("email");
    String password = body.get("password");
    UserEntity u = users.findByEmailOrThrow(email);
    if (!encoder.matches(password, u.getPasswordHash()))
      return ResponseEntity.status(401).body(Map.of("error","invalid_credentials"));
    String token = jwt.generate(u.getId().toString(), Map.of("email", u.getEmail()), ttl);
    return ResponseEntity.ok(Map.of("token", token));
  }
}
