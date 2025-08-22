package dm111.example.dm111.domain;

import jakarta.persistence.*;

@Entity @Table(name="restaurants")
public class RestaurantEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false)
  private String name;

  @ManyToOne(optional=false, fetch=FetchType.LAZY)
  @JoinColumn(name="owner_id")
  private UserEntity owner;

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }

  public String getName(){ return name; }
  public void setName(String name){ this.name = name; }

  public UserEntity getOwner(){ return owner; }
  public void setOwner(UserEntity owner){ this.owner = owner; }
}
