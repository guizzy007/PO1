package frontend;

import backend.modelos.Admin;
import backend.modelos.Cientista;
import backend.modelos.Colonia;
import backend.modelos.GestorColonia;
import backend.modelos.Habitante;
import backend.modelos.User;
import java.util.ArrayList;

/**
 * Ponto de entrada da aplicação em modo de texto (front-end).
 */
public class Main {

    public static void main(String[] args) {
        // TODO: Carregar estado guardado em ficheiro quando a persistência no backend existir.
        ArrayList<User> utilizadores = criarDadosIniciais();

        try {
            executarCicloPrincipal(utilizadores);
        } catch (IllegalStateException e) {
            System.out.println("\nEntrada terminada. A encerrar o programa.");
        }
    }

    private static void executarCicloPrincipal(ArrayList<User> utilizadores) {
        int opcao;
        do {
            Consola.titulo("Gestão de Colónias Planetárias");
            System.out.println("Contas de teste disponíveis:");
            System.out.println("  Admin:     admin@colonia.pt  (pass: admin123)");
            System.out.println("  Gestor:    gestor@colonia.pt (pass: gestor123)");
            System.out.println("  Cientista: ana@colonia.pt    (pass: 1234)");
            System.out.println();
            System.out.println("1. Autenticar-se");
            System.out.println("0. Sair");

            opcao = Consola.lerOpcao("Opção: ", 0, 1);

            if (opcao == 1) {
                autenticar(utilizadores);
            } else {
                // TODO: Guardar estado do sistema em ficheiro antes de sair.
                System.out.println("A sair do sistema. Até breve!");
            }
        } while (opcao != 0);
    }

    private static void autenticar(ArrayList<User> utilizadores) {
        Consola.titulo("Autenticação");
        String email = Consola.lerEmail("Email: ");
        String pass = Consola.lerTextoObrigatorio("Palavra-passe: ");

        User autenticado = procurarPorCredenciais(utilizadores, email, pass);
        if (autenticado == null) {
            System.out.println("Erro: email ou palavra-passe inválidos.");
            Consola.pausar();
            return;
        }

        // Encaminha o utilizador para o menu correspondente ao seu perfil.
        if (autenticado instanceof Admin admin) {
            new MenuAdmin(admin, utilizadores).mostrar();
        } else if (autenticado instanceof GestorColonia gestor) {
            new MenuGestor(gestor).mostrar();
        } else if (autenticado instanceof Habitante habitante) {
            new MenuHabitante(habitante, utilizadores).mostrar();
        }
    }

    private static User procurarPorCredenciais(ArrayList<User> utilizadores, String email, String pass) {
        for (User u : utilizadores) {
            if (u.getEmail().equalsIgnoreCase(email) && u.confirmarPass(pass)) {
                return u;
            }
        }
        return null;
    }

    public static boolean emailEmUso(ArrayList<User> utilizadores, String email, User ignorar) {
        for (User u : utilizadores) {
            if (u != ignorar && u.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    private static ArrayList<User> criarDadosIniciais() {
        // Dados de arranque temporários para testar o front-end sem persistência em ficheiro.
        ArrayList<User> lista = new ArrayList<>();
        Colonia coloniaInicial = new Colonia("Alpha-1", "Marte");
        lista.add(new Admin("Administrador Principal", "admin@colonia.pt", "admin123"));
        lista.add(new GestorColonia("Carlos Mendes", "gestor@colonia.pt", "gestor123", coloniaInicial));
        lista.add(new Cientista("Ana Silva", "ana@colonia.pt", coloniaInicial, "Astrobiologia", "1234"));
        return lista;
    }
}
