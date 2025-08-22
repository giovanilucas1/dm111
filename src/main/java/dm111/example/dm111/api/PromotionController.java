package dm111.example.dm111.api;

import dm111.example.dm111.domain.PromotionEntity;
import dm111.example.dm111.domain.RestaurantEntity;
import dm111.example.dm111.domain.UserEntity;
import dm111.example.dm111.repo.PromotionJpaRepository;
import dm111.example.dm111.repo.RestaurantJpaRepository;
import dm111.example.dm111.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/promotions")
public class PromotionController {

  private final PromotionJpaRepository promoRepo;
  private final RestaurantJpaRepository restRepo;

  public PromotionController(PromotionJpaRepository promoRepo, RestaurantJpaRepository restRepo){
    this.promoRepo = promoRepo;
    this.restRepo = restRepo;
  }

  @PostMapping
  public ResponseEntity<Long> create(@RequestBody Map<String,Object> body){
    Long restId = ((Number) body.get("restaurantId")).longValue();
    var rest = restRepo.findById(restId)
        .orElseThrow(() -> new RuntimeException("restaurant not found"));

    var p = new PromotionEntity();
    p.setRestaurant(rest);
    p.setTitle((String) body.get("title"));
    p.setCategory((String) body.get("category"));
    p.setPrice(new java.math.BigDecimal(body.get("price").toString()));
    // se tiver datas/descrição, set aqui também
    promoRepo.save(p);
    return ResponseEntity.ok(p.getId());
  }

  @GetMapping
  public List<PromotionEntity> list(@RequestParam(required = false) Long restaurantId){
    if(restaurantId == null) return promoRepo.findAll();
    return promoRepo.findByRestaurant_Id(restaurantId);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody Map<String,Object> body){
    var p = promoRepo.findById(id).orElseThrow();
    if(body.containsKey("title"))    p.setTitle((String) body.get("title"));
    if(body.containsKey("category")) p.setCategory((String) body.get("category"));
    if(body.containsKey("price"))    p.setPrice(new java.math.BigDecimal(body.get("price").toString()));
    if(body.containsKey("restaurantId")){
      Long rid = ((Number) body.get("restaurantId")).longValue();
      p.setRestaurant(restRepo.findById(rid).orElseThrow());
    }
    promoRepo.save(p);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){
    promoRepo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
