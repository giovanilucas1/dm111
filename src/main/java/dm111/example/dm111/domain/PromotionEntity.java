package dm111.example.dm111.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="promotions")
public class PromotionEntity {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false)
  private String title;

  private String description;

  @Column(nullable=false)
  private String category;

  @Column(nullable=false)
  private BigDecimal price;

  private LocalDate startDate;
  private LocalDate endDate;

  @ManyToOne(optional=false, fetch=FetchType.LAZY)
  @JoinColumn(name="restaurant_id")
  private RestaurantEntity restaurant;

  public Long getId(){ return id; } public void setId(Long id){ this.id = id; }
  public String getTitle(){ return title; } public void setTitle(String title){ this.title = title; }
  public String getDescription(){ return description; } public void setDescription(String description){ this.description = description; }
  public String getCategory(){ return category; } public void setCategory(String category){ this.category = category; }
  public BigDecimal getPrice(){ return price; } public void setPrice(BigDecimal price){ this.price = price; }
  public LocalDate getStartDate(){ return startDate; } public void setStartDate(LocalDate startDate){ this.startDate = startDate; }
  public LocalDate getEndDate(){ return endDate; } public void setEndDate(LocalDate endDate){ this.endDate = endDate; }
  public RestaurantEntity getRestaurant(){ return restaurant; } public void setRestaurant(RestaurantEntity restaurant){ this.restaurant = restaurant; }
}
