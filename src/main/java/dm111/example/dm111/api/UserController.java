package dm111.example.dm111.api;

import dm111.example.dm111.domain.UserEntity;
import dm111.example.dm111.dto.UserRequest;
import dm111.example.dm111.repo.UserJpaRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserController {
  private final UserJpaRepository repo;
  private final BCryptPasswordEncoder encoder;

  public UserController(UserJpaRepository repo, BCryptPasswordEncoder encoder){
    this.repo = repo; this.encoder = encoder;
  }

  public Long create(UserRequest r){
    UserEntity u = new UserEntity();
    u.setName(r.getName());
    u.setEmail(r.getEmail());
    u.setPasswordHash(encoder.encode(r.getPassword()));
    u.setPreferredCategories(r.getPreferredCategories());
    return repo.save(u).getId();
  }

  public UserEntity get(Long id){
    return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
  }

  public void update(Long id, UserRequest r){
    UserEntity u = get(id);
    u.setName(r.getName());
    u.setEmail(r.getEmail());
    if (r.getPassword()!=null && !r.getPassword().isBlank()){
      u.setPasswordHash(encoder.encode(r.getPassword()));
    }
    u.setPreferredCategories(r.getPreferredCategories());
    repo.save(u);
  }

  public void delete(Long id){ repo.deleteById(id); }

  public List<UserEntity> list(){ return repo.findAll(); }

  public UserEntity findByEmailOrThrow(String email){
    return repo.findByEmail(email).orElseThrow(() -> new RuntimeException("Invalid credentials"));
  }
}
