import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    UsuarioService usuarioService = new UsuarioService();
    int opc = 0;
    String nome;
    String email;
    int id;

    try {
      while(opc != 6) {
        System.out.println("=================================");
        System.out.println("----- Cadastrar Usuário -----");
        System.out.println("----- Listar Usuário -----");
        System.out.println("----- Buscar Usuario -----");
        System.out.println("----- Atualizar Usuario -----");
        System.out.println("----- Remover Usuario -----");
        System.out.println("----- SAIR -----");
        System.out.println("=================================");
        System.out.println();
        System.out.print("Digite a opção do menu desejada: ");
        opc = sc.nextInt();
        switch (opc) {

          case 1:
            sc.nextLine();
            System.out.print("Digite o nome: ");
            nome = sc.nextLine();
            System.out.print("Digite o email: ");
            email = sc.next();
            usuarioService.cadastrarUsuario(nome, email);
            break;
          case 2:
            usuarioService.listarUsuarios();
            break;
          case 3:
            System.out.print("Digite o id do usuario: ");
            id = sc.nextInt();
            usuarioService.buscarUsuario(id);
            break;
          case 4:
            System.out.print("Digite o id do usuario: ");
            id = sc.nextInt();
            sc.nextLine();
            System.out.print("Digite o nome: ");
            nome = sc.nextLine();
            System.out.print("Digite o email: ");
            email = sc.next();
            usuarioService.atualizarUsuario(id, nome, email);
            break;
          case 5:
            System.out.print("Digite o id do usuario: ");
            id = sc.nextInt();
            usuarioService.removerUsuario(id);
            break;
          case 6:
            System.out.println("VOCÊ SAIU DA APLICAÇÃO");
            break;
          default:
            System.out.println("Opção inválida! Escolha entre 1 e 6");
        }
      }

    } catch (InputMismatchException ex) {
      System.out.println("ERRO! DIGITE APENAS NUMEROS");
    }

    sc.close();
  }
}
