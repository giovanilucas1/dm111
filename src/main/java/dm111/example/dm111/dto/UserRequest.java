package dm111.example.dm111.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class UserRequest {
  @NotBlank private String name;
  @Email @NotBlank private String email;
  @NotBlank private String password; // para registro/atualização
  private List<String> preferredCategories;

  public String getName(){ return name; }
  public void setName(String name){ this.name = name; }
  public String getEmail(){ return email; }
  public void setEmail(String email){ this.email = email; }
  public String getPassword(){ return password; }
  public void setPassword(String password){ this.password = password; }
  public List<String> getPreferredCategories(){ return preferredCategories; }
  public void setPreferredCategories(List<String> preferredCategories){ this.preferredCategories = preferredCategories; }
}
