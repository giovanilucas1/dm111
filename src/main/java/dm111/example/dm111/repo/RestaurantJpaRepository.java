package dm111.example.dm111.repo;

import dm111.example.dm111.domain.RestaurantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RestaurantJpaRepository extends JpaRepository<RestaurantEntity, Long> {
  List<RestaurantEntity> findByOwner_Id(Long ownerId);
}
