import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UsuarioService implements UsuarioServiceInterface {
  Scanner sc  = new Scanner(System.in);
  List<Usuario> lista = new ArrayList<>();

  public void cadastrarUsuario(String nome, String email) {
    Integer id = gerarId();
    if (nome.isBlank() || nome.isEmpty()) {
      do {
        System.out.println("Nome invalido! Tente novamente!");
        System.out.print("Digite o nome do usuario: ");
        nome = sc.nextLine();
      } while(nome.isBlank());
    }

    if (email.isEmpty() || !email.contains("@")) {
      do {
        System.out.println("Email invalido! Tente novamente!");
        System.out.print("Digite o email do usuario: ");
        email = sc.next();
      } while(email.isEmpty() || !email.contains("@"));
    }

    lista.add(new Usuario(id, nome, email));
    System.out.println("Usuario " + nome + " com o id " + id + " foi cadastrado com sucesso!");
  }

  public void listarUsuarios() {
    for(Usuario usuario : lista) {
      System.out.println(usuario);
    }
  }

  public void buscarUsuario(Integer id) {
    if (id <= 0 && id > lista.size()) {
      System.out.println("ID invalido!");

    } else {
      for (int i = 0; i < lista.size(); ++i) {
        if (lista.get(i).getId() == id) {
          System.out.println(lista.get(i));
        }
      }
    }
  }

  public void atualizarUsuario(Integer id, String novoNome, String novoEmail) {
    if (id <= 0 && id > lista.size()) {
      System.out.println("ID invalido!");
    } else {
      for(int i = 0; i < lista.size(); ++i) {
        if (lista.get(i).getId() == id) {
          lista.get(i).setNome(novoNome);
          lista.get(i).setEmail(novoEmail);
          lista.get(i).setId(id);
          System.out.println("Usuario com o id " + id + " foi atualizado com sucesso!");
        }
      }
    }

  }

  public void removerUsuario(Integer id) {
    if (id <= 0 && id > lista.size()) {
      System.out.println("ID invalido!");
    } else {
      for(int i = 0; i < lista.size(); ++i) {
        if (lista.get(i).getId() == id) {
          System.out.println("Usuario removido com sucesso!");
          lista.remove(i);
        }
      }
    }

  }

  public Integer gerarId() {
    int id = 0;
    for(int i = 0; i <= lista.size(); ++i) {
      ++id;
    }
    return id;
  }
}
