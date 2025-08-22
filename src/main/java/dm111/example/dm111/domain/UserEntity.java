package dm111.example.dm111.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity @Table(name="users")
public class UserEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false)
  private String name;

  @Column(nullable=false, unique=true)
  private String email;

  @Column(nullable=false)
  private String passwordHash; // BCrypt

  @ElementCollection
  @CollectionTable(name="user_categories", joinColumns=@JoinColumn(name="user_id"))
  @Column(name="category")
  private List<String> preferredCategories;

  // getters/setters
  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }

  public String getName(){ return name; }
  public void setName(String name){ this.name = name; }

  public String getEmail(){ return email; }
  public void setEmail(String email){ this.email = email; }

  public String getPasswordHash(){ return passwordHash; }
  public void setPasswordHash(String passwordHash){ this.passwordHash = passwordHash; }

  public List<String> getPreferredCategories(){ return preferredCategories; }
  public void setPreferredCategories(List<String> preferredCategories){ this.preferredCategories = preferredCategories; }
}
