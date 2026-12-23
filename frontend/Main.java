package frontend;

import backend.modelos.Admin;
import backend.modelos.Cientista;
import backend.modelos.Colonia;
import backend.modelos.Descoberta;
import backend.modelos.Engenheiro;
import backend.modelos.EstadoMissao;
import backend.modelos.Explorador;
import backend.modelos.GestorColonia;
import backend.modelos.Habitante;
import backend.modelos.Missao;
import backend.modelos.User;
import java.time.LocalDate;
import java.util.ArrayList;


// main do frontend 
 
public class Main {

    public static void main(String[] args) {
        // todo: carregar dados do ficheiro qd houver persistencia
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
            System.out.println("  Admin:      joao@gmail.com   (pass: 6767)");
            System.out.println("  Gestor:     gui@gmail.com    (pass: 6767)");
            System.out.println("  Cientista:  afonso@gmail.com (pass: 1234)");
            System.out.println("  Engenheiro: marta@gmail.com  (pass: 1234)");
            System.out.println("  Explorador: diogo@gmail.com  (pass: 1234)");
            System.out.println("  Gestor 2:   ines@gmail.com   (pass: 6767)");
            System.out.println();
            System.out.println("1. Autenticar-se");
            System.out.println("0. Sair");

            opcao = Consola.lerOpcao("Opção: ", 0, 1);

            if (opcao == 1) {
                autenticar(utilizadores);
            } else {
                // todo: gravar dados no ficheiro antes de sair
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

        // encaminha o user para o menu correspondente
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
        // dados iniciais so pra testar sem ficheiro
        ArrayList<User> lista = new ArrayList<>();
        Colonia coloniaAlpha = new Colonia("Alpha-1", "Marte");
        Colonia coloniaBeta = new Colonia("Beta-2", "Europa");

        Admin joao = new Admin("João Cruz", "joao@gmail.com", "6767");
        GestorColonia gui = new GestorColonia("Gui", "gui@gmail.com", "6767", coloniaAlpha);
        Cientista afonso = new Cientista("Afonso", "afonso@gmail.com", coloniaAlpha, "Astrobiologia", "1234");
        Engenheiro marta = new Engenheiro("Marta Silva", "marta@gmail.com", "Engenheiro", coloniaAlpha, "Propulsão", "1234");
        Explorador diogo = new Explorador("Diogo Alves", "diogo@gmail.com", "Explorador", coloniaBeta, "1234");
        GestorColonia ines = new GestorColonia("Inês Costa", "ines@gmail.com", "6767", coloniaBeta);

        coloniaAlpha.adicionarHabitante(afonso);
        coloniaAlpha.adicionarHabitante(marta);
        coloniaBeta.adicionarHabitante(diogo);

        Missao missao1 = new Missao("Exploração Norte", "Analisar amostras de solo marciano", gui, coloniaAlpha);
        missao1.adicionarMembro(afonso);
        missao1.adicionarMembro(marta);
        missao1.setEstado(EstadoMissao.EM_CURSO);
        new Descoberta(missao1, afonso, "Água", LocalDate.of(2026, 12, 10), "Vestígios de gelo subterrâneo");

        lista.add(joao);
        lista.add(gui);
        lista.add(afonso);
        lista.add(marta);
        lista.add(diogo);
        lista.add(ines);
        return lista;
    }
}
