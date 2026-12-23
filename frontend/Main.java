package frontend;

import backend.PersistenciaDados;
import backend.SistemaColonias;
import backend.modelos.Admin;
import backend.modelos.Cientista;
import backend.modelos.Colonia;
import backend.modelos.Engenheiro;
import backend.modelos.EstadoMissao;
import backend.modelos.Explorador;
import backend.modelos.GestorColonia;
import backend.modelos.Habitante;
import backend.modelos.Missao;
import backend.modelos.User;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        SistemaColonias sistema = PersistenciaDados.carregar();
        if (sistema == null) {
            sistema = criarDadosIniciais();
        }

        try {
            executarCicloPrincipal(sistema);
        } catch (IllegalStateException e) {
            System.out.println("\nEntrada terminada. A encerrar o programa.");
        }
    }

    private static void executarCicloPrincipal(SistemaColonias sistema) {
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
                autenticar(sistema);
            } else {
                PersistenciaDados.guardar(sistema);
                System.out.println("A sair do sistema. Até breve!");
            }
        } while (opcao != 0);
    }

    private static void autenticar(SistemaColonias sistema) {
        Consola.titulo("Autenticação");
        String email = Consola.lerEmail("Email: ");
        String pass = Consola.lerTextoObrigatorio("Palavra-passe: ");

        User autenticado = sistema.autenticar(email, pass);
        if (autenticado == null) {
            System.out.println("Erro: email ou palavra-passe inválidos.");
            Consola.pausar();
            return;
        }

        if (autenticado instanceof Admin admin) {
            new MenuAdmin(admin, sistema).mostrar();
        } else if (autenticado instanceof GestorColonia gestor) {
            new MenuGestor(gestor, sistema).mostrar();
        } else if (autenticado instanceof Habitante habitante) {
            new MenuHabitante(habitante, sistema).mostrar();
        }
    }

    private static SistemaColonias criarDadosIniciais() {
        SistemaColonias sistema = new SistemaColonias();
        sistema.criarColonia("Alpha-1", "Marte");
        sistema.criarColonia("Beta-2", "Europa");

        Colonia coloniaAlpha = sistema.procurarColoniaPorNome("Alpha-1");
        Colonia coloniaBeta = sistema.procurarColoniaPorNome("Beta-2");

        GestorColonia gui = new GestorColonia("Gui", "gui@gmail.com", "6767", coloniaAlpha);
        GestorColonia ines = new GestorColonia("Inês Costa", "ines@gmail.com", "6767", coloniaBeta);
        Cientista afonso = new Cientista("Afonso", "afonso@gmail.com", coloniaAlpha, "Astrobiologia", "1234");
        Engenheiro marta = new Engenheiro("Marta Silva", "marta@gmail.com", "Engenheiro", coloniaAlpha, "Propulsão", "1234");
        Explorador diogo = new Explorador("Diogo Alves", "diogo@gmail.com", "Explorador", coloniaBeta, "1234");

        sistema.registarGestor(gui);
        sistema.registarGestor(ines);
        sistema.registarHabitante(afonso);
        sistema.registarHabitante(marta);
        sistema.registarHabitante(diogo);

        Missao missao1 = sistema.criarMissao("Exploração Norte", "Analisar amostras de solo marciano", gui, coloniaAlpha);
        sistema.adicionarParticipanteMissao(missao1.getId(), afonso.getId());
        sistema.adicionarParticipanteMissao(missao1.getId(), marta.getId());
        sistema.avancarEstadoMissao(missao1.getId()); // passa para EM_CURSO
        sistema.registarDescoberta(missao1.getId(), afonso.getId(), "Água", LocalDate.of(2026, 12, 10), "Vestígios de gelo subterrâneo");

        return sistema;
    }
}