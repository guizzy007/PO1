package frontend;

import backend.modelos.Admin;
import backend.modelos.Cientista;
import backend.modelos.Colonia;
import backend.modelos.Engenheiro;
import backend.modelos.Explorador;
import backend.modelos.Habitante;
import backend.modelos.User;
import java.util.ArrayList;

/**
 * Menu de interação em modo de texto para Administradores.
 */
public class MenuAdmin {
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

        // TODO: Selecionar a partir da lista global de colónias quando o gestor de colónias estiver ligado ao front-end.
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

    /**
     * Submenu para gestão de gestores de colónia.
     * Mantém a navegação funcional enquanto a integração com o backend é concluída.
     */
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
                    // Volta ao menu principal do administrador.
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

        // TODO: Instanciar GestorColonia no backend e adicionar à lista de utilizadores.
        System.out.println("Dados recolhidos para o gestor \"" + nome + "\" (colónia: " + nomeColonia + ").");
        System.out.println("Em desenvolvimento: aguardando ligação com GestorColonia no backend.");
        Consola.pausar();
    }

    private void removerGestorPlaceholder() {
        Consola.titulo("Remover Gestor de Colónia");
        int id = Consola.lerInteiro("ID do gestor a remover: ");
        if (Consola.confirmar("Confirmar remoção do gestor com ID " + id + "?")) {
            // TODO: Procurar GestorColonia por ID na lista de utilizadores e remover.
            System.out.println("Em desenvolvimento: remoção será ligada ao backend.");
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    private void listarGestoresPlaceholder() {
        Consola.titulo("Gestores de Colónia Registados");
        // TODO: Filtrar e listar todos os utilizadores do tipo GestorColonia.
        System.out.println("Em desenvolvimento: listagem de gestores será ligada ao backend.");
        Consola.pausar();
    }

    private void associarGestorColoniaPlaceholder() {
        Consola.titulo("Associar Gestor a Colónia");
        int idGestor = Consola.lerInteiro("ID do gestor: ");
        String nomeColonia = Consola.lerTextoObrigatorio("Nome da colónia de destino: ");
        // TODO: Associar o gestor selecionado à colónia no backend.
        System.out.println("Pré-visualização: associar gestor #" + idGestor + " à colónia \"" + nomeColonia + "\".");
        System.out.println("Em desenvolvimento: associação será ligada ao backend.");
        Consola.pausar();
    }

    /**
     * Submenu para criação, listagem, edição e remoção de colónias.
     */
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
                    // Volta ao menu principal do administrador.
                }
            }
        } while (opcao != 0);
    }

    private void criarColoniaPlaceholder() {
        Consola.titulo("Criar Nova Colónia");
        String nome = Consola.lerTextoObrigatorio("Nome da colónia: ");
        String planeta = Consola.lerTextoObrigatorio("Planeta: ");
        // TODO: Criar Colonia no backend e guardar na lista global de colónias.
        System.out.println("Dados recolhidos: Colónia \"" + nome + "\" em " + planeta + ".");
        System.out.println("Em desenvolvimento: criação será ligada ao GestorColonias no backend.");
        Consola.pausar();
    }

    private void listarColoniasPlaceholder() {
        Consola.titulo("Colónias Registadas");
        // TODO: Percorrer e imprimir todas as colónias guardadas no backend.
        System.out.println("Em desenvolvimento: listagem de colónias será ligada ao backend.");
        Consola.pausar();
    }

    private void editarColoniaPlaceholder() {
        Consola.titulo("Editar Colónia");
        int id = Consola.lerInteiro("ID da colónia a editar: ");
        String novoNome = Consola.lerTextoObrigatorio("Novo nome da colónia: ");
        String novoPlaneta = Consola.lerTextoObrigatorio("Novo planeta: ");
        // TODO: Procurar colónia por ID no backend e atualizar nome/planeta.
        System.out.println("Pré-visualização: colónia #" + id + " -> \"" + novoNome + "\" (" + novoPlaneta + ").");
        System.out.println("Em desenvolvimento: edição será ligada ao backend.");
        Consola.pausar();
    }

    private void removerColoniaPlaceholder() {
        Consola.titulo("Remover Colónia");
        int id = Consola.lerInteiro("ID da colónia a remover: ");
        if (Consola.confirmar("Tem a certeza que deseja remover a colónia #" + id + "?")) {
            // TODO: Remover colónia por ID no backend (verificando se tem habitantes associados).
            System.out.println("Em desenvolvimento: remoção será ligada ao backend.");
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    /**
     * Mostra estatísticas globais do sistema com detalhe por tipo de utilizador.
     */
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
        // TODO: Substituir placeholders abaixo pelos totais reais de colónias, missões e descobertas.
        System.out.println("Colónias, Missões e Descobertas:");
        System.out.println("  Colónias registadas:  0 (em desenvolvimento)");
        System.out.println("  Missões em curso:     0 (em desenvolvimento)");
        System.out.println("  Descobertas totais:   0 (em desenvolvimento)");
        Consola.pausar();
    }
}
