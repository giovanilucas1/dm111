package dm111.example.dm111.api;

import dm111.example.dm111.domain.RestaurantEntity;
import dm111.example.dm111.domain.UserEntity;
import dm111.example.dm111.repo.RestaurantJpaRepository;
import dm111.example.dm111.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

  private final RestaurantJpaRepository repo;
  private final UserService users;

  public RestaurantController(RestaurantJpaRepository repo, UserService users){
    this.repo = repo; this.users = users;
  }

  @PostMapping
  public ResponseEntity<Long> create(@RequestBody Map<String, Object> body){
    String name = (String) body.get("name");
    Number ownerId = (Number) body.get("ownerId");
    if (name == null || name.isBlank() || ownerId == null)
      return ResponseEntity.badRequest().build();
    UserEntity owner = users.get(ownerId.longValue());
    RestaurantEntity r = new RestaurantEntity();
    r.setName(name); r.setOwner(owner);
    return ResponseEntity.ok(repo.save(r).getId());
  }

  @GetMapping("/{id}")
  public RestaurantEntity get(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }

  @PutMapping("/{id}")
  public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody Map<String, Object> body){
    RestaurantEntity r = repo.findById(id).orElseThrow();
    if (body.containsKey("name")) r.setName((String) body.get("name"));
    if (body.containsKey("ownerId")) {
      Number ownerId = (Number) body.get("ownerId");
      r.setOwner(users.get(ownerId.longValue()));
    }
    repo.save(r);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){
    repo.deleteById(id); return ResponseEntity.noContent().build();
  }

  @GetMapping
  public List<RestaurantEntity> list(@RequestParam(required=false) Long ownerId){
    return ownerId == null ? repo.findAll() : repo.findByOwner_Id(ownerId);
  }
}
