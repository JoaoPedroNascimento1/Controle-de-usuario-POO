public class Usuario {
  private Integer id;
  private String nome;
  private String email;

  public Usuario() {
  }

  public Usuario(int id, String nome, String email) {
    this.id = id;
    this.nome = nome;
    this.email = email;
  }

  public int getId() {
    return this.id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getNome() {
    return this.nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getEmail() {
    return this.email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String toString() {
    return "ID: " + this.id + ", Nome: " + this.nome + ", Email: " + this.email;
  }
}
