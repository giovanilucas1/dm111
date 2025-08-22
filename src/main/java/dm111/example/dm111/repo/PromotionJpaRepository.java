package dm111.example.dm111.repo;

import dm111.example.dm111.domain.PromotionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PromotionJpaRepository extends JpaRepository<PromotionEntity, Long> {
  List<PromotionEntity> findByRestaurant_Id(Long restaurantId);
  List<PromotionEntity> findByCategoryIn(java.util.List<String> categories);
}
