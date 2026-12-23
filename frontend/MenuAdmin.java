package frontend;

import backend.modelos.Admin;
import backend.modelos.Cientista;
import backend.modelos.Colonia;
import backend.modelos.Engenheiro;
import backend.modelos.Explorador;
import backend.modelos.Habitante;
import backend.modelos.User;
import java.util.ArrayList;


// menu de interação em modo de texto para Admin
 
public class MenuAdmin implements Menu {
    private final Admin admin;
    private final ArrayList<User> utilizadores;

    public MenuAdmin(Admin admin, ArrayList<User> utilizadores) {
        this.admin = admin;
        this.utilizadores = utilizadores;
    }

    public void mostrar() {
        int opcao;
        do {
            Consola.titulo("Menu Administrador - " + admin.getNomeCompleto());
            System.out.println("1. Adicionar habitante");
            System.out.println("2. Remover habitante");
            System.out.println("3. Listar utilizadores");
            System.out.println("4. Adicionar/remover gestores de colónia");
            System.out.println("5. Criar e gerir colónias");
            System.out.println("6. Monitorizar estatísticas e progresso das missões");
            System.out.println("0. Terminar sessão");

            opcao = Consola.lerOpcao("Opção: ", 0, 6);

            switch (opcao) {
                case 1 -> adicionarHabitante();
                case 2 -> removerHabitante();
                case 3 -> listarUtilizadores();
                case 4 -> gerirGestores();
                case 5 -> gerirColonias();
                case 6 -> monitorizarEstatisticas();
                case 0 -> System.out.println("Sessão terminada.");
            }
        } while (opcao != 0);
    }

    private void adicionarHabitante() {
        Consola.titulo("Adicionar Habitante");
        System.out.println("Tipo de habitante:");
        System.out.println("1. Cientista");
        System.out.println("2. Engenheiro");
        System.out.println("3. Explorador");
        int tipo = Consola.lerOpcao("Escolha: ", 1, 3);

        String nome = Consola.lerTextoObrigatorio("Nome completo: ");
        String email = Consola.lerEmail("Email institucional: ");
        if (Main.emailEmUso(utilizadores, email, null)) {
            System.out.println("Erro: já existe um utilizador registado com esse email.");
            Consola.pausar();
            return;
        }

        try {
            // todo: escolher da lista de colonias qd ligar ao backend
            String nomeColonia = Consola.lerTextoObrigatorio("Nome da colónia: ");
            Colonia colonia = new Colonia(nomeColonia, "Por definir");
            String pass = Consola.lerTextoObrigatorio("Palavra-passe inicial: ");

            Habitante novo = switch (tipo) {
                case 1 -> {
                    String area = Consola.lerTextoObrigatorio("Área científica principal: ");
                    yield new Cientista(nome, email, colonia, area, pass);
                }
                case 2 -> {
                    String esp = Consola.lerTextoObrigatorio("Especialidade técnica: ");
                    yield new Engenheiro(nome, email, "Engenheiro", colonia, esp, pass);
                }
                default -> new Explorador(nome, email, "Explorador", colonia, pass);
            };

            utilizadores.add(novo);
            System.out.println("Habitante adicionado com sucesso (ID " + novo.getId() + ").");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar habitante: " + e.getMessage());
        }
        Consola.pausar();
    }

    private void removerHabitante() {
        Consola.titulo("Remover Habitante");
        boolean temHabitantes = false;
        for (User u : utilizadores) {
            if (u instanceof Habitante) {
                System.out.println(u);
                temHabitantes = true;
            }
        }

        if (!temHabitantes) {
            System.out.println("Não existem habitantes registados.");
            Consola.pausar();
            return;
        }

        int id = Consola.lerInteiro("ID do habitante a remover: ");
        for (int i = 0; i < utilizadores.size(); i++) {
            User u = utilizadores.get(i);
            if (u instanceof Habitante && u.getId() == id) {
                if (Consola.confirmar("Remover " + u.getNomeCompleto() + "?")) {
                    utilizadores.remove(i);
                    System.out.println("Habitante removido com sucesso.");
                } else {
                    System.out.println("Operação cancelada.");
                }
                Consola.pausar();
                return;
            }
        }

        System.out.println("Nenhum habitante encontrado com o ID " + id + ".");
        Consola.pausar();
    }

    private void listarUtilizadores() {
        Consola.titulo("Utilizadores Registados");
        if (utilizadores.isEmpty()) {
            System.out.println("Não existem utilizadores registados.");
        } else {
            for (User u : utilizadores) {
                System.out.println(u);
            }
        }
        Consola.pausar();
    }

    // submenu pra gerir gestores
    private void gerirGestores() {
        int opcao;
        do {
            Consola.titulo("Gerir Gestores de Colónia");
            System.out.println("1. Adicionar gestor de colónia");
            System.out.println("2. Remover gestor de colónia");
            System.out.println("3. Listar gestores de colónia");
            System.out.println("4. Associar gestor a uma colónia");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 4);

            switch (opcao) {
                case 1 -> adicionarGestorPlaceholder();
                case 2 -> removerGestorPlaceholder();
                case 3 -> listarGestoresPlaceholder();
                case 4 -> associarGestorColoniaPlaceholder();
                case 0 -> {
                    // volta ao menu do admin
                }
            }
        } while (opcao != 0);
    }

    private void adicionarGestorPlaceholder() {
        Consola.titulo("Adicionar Gestor de Colónia");
        String nome = Consola.lerTextoObrigatorio("Nome completo: ");
        String email = Consola.lerEmail("Email institucional: ");
        if (Main.emailEmUso(utilizadores, email, null)) {
            System.out.println("Erro: já existe um utilizador registado com esse email.");
            Consola.pausar();
            return;
        }
        String nomeColonia = Consola.lerTextoObrigatorio("Colónia atribuída: ");
        Consola.lerTextoObrigatorio("Palavra-passe inicial: ");

        // todo: criar gestor e por na lista
        System.out.println("Dados recolhidos para o gestor \"" + nome + "\" (colónia: " + nomeColonia + ").");
        System.out.println("Em desenvolvimento: aguardando ligação com GestorColonia no backend.");
        Consola.pausar();
    }

    private void removerGestorPlaceholder() {
        Consola.titulo("Remover Gestor de Colónia");
        int id = Consola.lerInteiro("ID do gestor a remover: ");
        if (Consola.confirmar("Confirmar remoção do gestor com ID " + id + "?")) {
            // todo: procurar gestor por id e apagar
            System.out.println("Em desenvolvimento: remoção será ligada ao backend.");
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    private void listarGestoresPlaceholder() {
        Consola.titulo("Gestores de Colónia Registados");
        // todo: listar so os gestores
        System.out.println("Em desenvolvimento: listagem de gestores será ligada ao backend.");
        Consola.pausar();
    }

    private void associarGestorColoniaPlaceholder() {
        Consola.titulo("Associar Gestor a Colónia");
        int idGestor = Consola.lerInteiro("ID do gestor: ");
        String nomeColonia = Consola.lerTextoObrigatorio("Nome da colónia de destino: ");
        // todo: ligar gestor a colonia
        System.out.println("Pré-visualização: associar gestor #" + idGestor + " à colónia \"" + nomeColonia + "\".");
        System.out.println("Em desenvolvimento: associação será ligada ao backend.");
        Consola.pausar();
    }

    // submenu para edicao e criacao de coloniis
     
    private void gerirColonias() {
        int opcao;
        do {
            Consola.titulo("Criar e Gerir Colónias");
            System.out.println("1. Criar nova colónia");
            System.out.println("2. Listar colónias existentes");
            System.out.println("3. Editar dados de uma colónia");
            System.out.println("4. Remover colónia");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 4);

            switch (opcao) {
                case 1 -> criarColoniaPlaceholder();
                case 2 -> listarColoniasPlaceholder();
                case 3 -> editarColoniaPlaceholder();
                case 4 -> removerColoniaPlaceholder();
                case 0 -> {
                    // volta ao menu do admin
                }
            }
        } while (opcao != 0);
    }

    private void criarColoniaPlaceholder() {
        Consola.titulo("Criar Nova Colónia");
        String nome = Consola.lerTextoObrigatorio("Nome da colónia: ");
        String planeta = Consola.lerTextoObrigatorio("Planeta: ");
        // todo: criar colonia no backend
        System.out.println("Dados recolhidos: Colónia \"" + nome + "\" em " + planeta + ".");
        System.out.println("Em desenvolvimento: criação será ligada ao GestorColonias no backend.");
        Consola.pausar();
    }

    private void listarColoniasPlaceholder() {
        Consola.titulo("Colónias Registadas");
        // todo: mostrar as colonias todas
        System.out.println("Em desenvolvimento: listagem de colónias será ligada ao backend.");
        Consola.pausar();
    }

    private void editarColoniaPlaceholder() {
        Consola.titulo("Editar Colónia");
        int id = Consola.lerInteiro("ID da colónia a editar: ");
        String novoNome = Consola.lerTextoObrigatorio("Novo nome da colónia: ");
        String novoPlaneta = Consola.lerTextoObrigatorio("Novo planeta: ");
        // todo: procurar colonia pelo id e editar
        System.out.println("Pré-visualização: colónia #" + id + " -> \"" + novoNome + "\" (" + novoPlaneta + ").");
        System.out.println("Em desenvolvimento: edição será ligada ao backend.");
        Consola.pausar();
    }

    private void removerColoniaPlaceholder() {
        Consola.titulo("Remover Colónia");
        int id = Consola.lerInteiro("ID da colónia a remover: ");
        if (Consola.confirmar("Tem a certeza que deseja remover a colónia #" + id + "?")) {
            // todo: apagar colonia (ver se n tem habitantes)
            System.out.println("Em desenvolvimento: remoção será ligada ao backend.");
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    // mostra as stats gerais do sistema
    private void monitorizarEstatisticas() {
        Consola.titulo("Estatísticas Globais e Progresso");
        int totalAdmins = 0;
        int totalCientistas = 0;
        int totalEngenheiros = 0;
        int totalExploradores = 0;

        for (User u : utilizadores) {
            if (u instanceof Admin) {
                totalAdmins++;
            } else if (u instanceof Cientista) {
                totalCientistas++;
            } else if (u instanceof Engenheiro) {
                totalEngenheiros++;
            } else if (u instanceof Explorador) {
                totalExploradores++;
            }
        }

        int totalHabitantes = totalCientistas + totalEngenheiros + totalExploradores;
        System.out.println("Utilizadores:");
        System.out.println("  Administradores: " + totalAdmins);
        System.out.println("  Habitantes:      " + totalHabitantes
                + " (Cientistas: " + totalCientistas
                + ", Engenheiros: " + totalEngenheiros
                + ", Exploradores: " + totalExploradores + ")");
        System.out.println();
        // todo: trocar estes 0 pelos valores reais
        System.out.println("Colónias, Missões e Descobertas:");
        System.out.println("  Colónias registadas:  0 (em desenvolvimento)");
        System.out.println("  Missões em curso:     0 (em desenvolvimento)");
        System.out.println("  Descobertas totais:   0 (em desenvolvimento)");
        Consola.pausar();
    }
}
