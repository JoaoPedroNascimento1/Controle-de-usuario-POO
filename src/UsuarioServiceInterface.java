public interface UsuarioServiceInterface {
  void cadastrarUsuario(String nome, String email);

  void listarUsuarios();

  void buscarUsuario(Integer id);

  void atualizarUsuario(Integer id, String nome, String email);

  void removerUsuario(Integer id);
}
