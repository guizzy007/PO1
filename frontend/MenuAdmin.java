package frontend;

import backend.SistemaColonias;
import backend.modelos.Admin;
import backend.modelos.Cientista;
import backend.modelos.Colonia;
import backend.modelos.Engenheiro;
import backend.modelos.EstadoMissao;
import backend.modelos.Explorador;
import backend.modelos.GestorColonia;
import backend.modelos.Habitante;
import backend.modelos.User;
import java.util.List;

// menu de interação em modo de texto para Admin
public class MenuAdmin implements Menu {
    private final Admin admin;
    private final SistemaColonias sistema;

    public MenuAdmin(Admin admin, SistemaColonias sistema) {
        this.admin = admin;
        this.sistema = sistema;
    }

    @Override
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
        List<Colonia> colonias = sistema.getColonias();
        if (colonias.isEmpty()) {
            System.out.println("Erro: crie primeiro uma colónia antes de adicionar habitantes.");
            Consola.pausar();
            return;
        }

        System.out.println("Tipo de habitante:");
        System.out.println("1. Cientista");
        System.out.println("2. Engenheiro");
        System.out.println("3. Explorador");
        int tipo = Consola.lerOpcao("Escolha: ", 1, 3);

        String nome = Consola.lerTextoObrigatorio("Nome completo: ");
        String email = Consola.lerEmail("Email institucional: ");
        if (sistema.emailJaExiste(email, null)) {
            System.out.println("Erro: já existe um utilizador registado com esse email.");
            Consola.pausar();
            return;
        }

        System.out.println("Colónias disponíveis:");
        for (Colonia c : colonias) {
            System.out.println("  ID " + c.getId() + " - " + c.getNome() + " (" + c.getPlaneta() + ")");
        }
        int idColonia = Consola.lerInteiro("ID da colónia: ");
        Colonia colonia = sistema.procurarColoniaPorId(idColonia);
        if (colonia == null) {
            System.out.println("Erro: colónia não encontrada.");
            Consola.pausar();
            return;
        }

        String pass = Consola.lerTextoObrigatorio("Palavra-passe inicial: ");

        try {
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

            if (sistema.registarHabitante(novo)) {
                System.out.println("Habitante adicionado com sucesso (ID " + novo.getId() + ").");
            } else {
                System.out.println("Erro: não foi possível registar o habitante.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar habitante: " + e.getMessage());
        }
        Consola.pausar();
    }

    private void removerHabitante() {
        Consola.titulo("Remover Habitante");
        List<Habitante> habitantes = sistema.getHabitantes();
        if (habitantes.isEmpty()) {
            System.out.println("Não existem habitantes registados.");
            Consola.pausar();
            return;
        }

        for (Habitante h : habitantes) {
            System.out.println(h);
        }

        int id = Consola.lerInteiro("ID do habitante a remover: ");
        User u = sistema.procurarUserPorId(id);
        if (!(u instanceof Habitante)) {
            System.out.println("Nenhum habitante encontrado com o ID " + id + ".");
            Consola.pausar();
            return;
        }

        if (Consola.confirmar("Remover " + u.getNomeCompleto() + "?")) {
            if (sistema.removerUser(id)) {
                System.out.println("Habitante removido com sucesso.");
            } else {
                System.out.println("Erro ao remover habitante.");
            }
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    private void listarUtilizadores() {
        Consola.titulo("Utilizadores Registados");
        List<User> utilizadores = sistema.getUsers();
        if (utilizadores.isEmpty()) {
            System.out.println("Não existem utilizadores registados.");
        } else {
            for (User u : utilizadores) {
                System.out.println(u);
            }
        }
        Consola.pausar();
    }

    // submenu para gerir gestores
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
                case 1 -> adicionarGestor();
                case 2 -> removerGestor();
                case 3 -> listarGestores();
                case 4 -> associarGestorColonia();
                case 0 -> {
                    // volta ao menu do admin
                }
            }
        } while (opcao != 0);
    }

    private void adicionarGestor() {
        Consola.titulo("Adicionar Gestor de Colónia");
        String nome = Consola.lerTextoObrigatorio("Nome completo: ");
        String email = Consola.lerEmail("Email institucional: ");
        if (sistema.emailJaExiste(email, null)) {
            System.out.println("Erro: já existe um utilizador registado com esse email.");
            Consola.pausar();
            return;
        }

        Colonia colonia = null;
        List<Colonia> colonias = sistema.getColonias();
        if (!colonias.isEmpty()) {
            System.out.println("Colónias disponíveis (0 para deixar sem colónia):");
            for (Colonia c : colonias) {
                System.out.println("  ID " + c.getId() + " - " + c.getNome() + " (" + c.getPlaneta() + ")");
            }
            int idColonia = Consola.lerInteiro("ID da colónia: ");
            if (idColonia != 0) {
                colonia = sistema.procurarColoniaPorId(idColonia);
                if (colonia == null) {
                    System.out.println("Erro: colónia não encontrada.");
                    Consola.pausar();
                    return;
                }
            }
        }

        String pass = Consola.lerTextoObrigatorio("Palavra-passe inicial: ");
        try {
            GestorColonia novo = new GestorColonia(nome, email, pass, colonia);
            if (sistema.registarGestor(novo)) {
                System.out.println("Gestor registado com sucesso (ID " + novo.getId() + ").");
            } else {
                System.out.println("Erro: não foi possível registar o gestor.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        Consola.pausar();
    }

    private void removerGestor() {
        Consola.titulo("Remover Gestor de Colónia");
        List<GestorColonia> gestores = sistema.getGestores();
        if (gestores.isEmpty()) {
            System.out.println("Não existem gestores registados.");
            Consola.pausar();
            return;
        }
        for (GestorColonia g : gestores) {
            System.out.println(g);
        }

        int id = Consola.lerInteiro("ID do gestor a remover: ");
        User u = sistema.procurarUserPorId(id);
        if (!(u instanceof GestorColonia)) {
            System.out.println("Nenhum gestor encontrado com o ID " + id + ".");
            Consola.pausar();
            return;
        }

        if (Consola.confirmar("Confirmar remoção do gestor " + u.getNomeCompleto() + "?")) {
            if (sistema.removerUser(id)) {
                System.out.println("Gestor removido com sucesso.");
            } else {
                System.out.println("Erro: não é possível remover um gestor que supervisiona missões.");
            }
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    private void listarGestores() {
        Consola.titulo("Gestores de Colónia Registados");
        List<GestorColonia> gestores = sistema.getGestores();
        if (gestores.isEmpty()) {
            System.out.println("Não existem gestores registados.");
        } else {
            for (GestorColonia g : gestores) {
                System.out.println(g);
            }
        }
        Consola.pausar();
    }

    private void associarGestorColonia() {
        Consola.titulo("Associar Gestor a Colónia");
        listarGestores();
        if (sistema.getGestores().isEmpty() || sistema.getColonias().isEmpty()) {
            return;
        }
        int idGestor = Consola.lerInteiro("ID do gestor: ");
        System.out.println("Colónias disponíveis:");
        for (Colonia c : sistema.getColonias()) {
            System.out.println("  ID " + c.getId() + " - " + c.getNome() + " (" + c.getPlaneta() + ")");
        }
        int idColonia = Consola.lerInteiro("ID da colónia de destino: ");

        if (sistema.associarGestorAColonia(idGestor, idColonia)) {
            System.out.println("Gestor associado à colónia com sucesso.");
        } else {
            System.out.println("Erro: verifique se o ID do gestor e da colónia são válidos.");
        }
        Consola.pausar();
    }

    // submenu para edição e criação de colónias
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
                case 1 -> criarColonia();
                case 2 -> listarColonias();
                case 3 -> editarColonia();
                case 4 -> removerColonia();
                case 0 -> {
                    // volta ao menu do admin
                }
            }
        } while (opcao != 0);
    }

    private void criarColonia() {
        Consola.titulo("Criar Nova Colónia");
        String nome = Consola.lerTextoObrigatorio("Nome da colónia: ");
        String planeta = Consola.lerTextoObrigatorio("Planeta: ");
        if (sistema.criarColonia(nome, planeta)) {
            System.out.println("Colónia \"" + nome + "\" criada com sucesso.");
        } else {
            System.out.println("Erro: já existe uma colónia com esse nome ou os dados são inválidos.");
        }
        Consola.pausar();
    }

    private void listarColonias() {
        Consola.titulo("Colónias Registadas");
        List<Colonia> colonias = sistema.getColonias();
        if (colonias.isEmpty()) {
            System.out.println("Não existem colónias registadas.");
        } else {
            for (Colonia c : colonias) {
                System.out.println(c);
            }
        }
        Consola.pausar();
    }

    private void editarColonia() {
        Consola.titulo("Editar Colónia");
        listarColonias();
        if (sistema.getColonias().isEmpty()) {
            return;
        }
        int id = Consola.lerInteiro("ID da colónia a editar: ");
        String novoNome = Consola.lerTextoObrigatorio("Novo nome da colónia: ");
        String novoPlaneta = Consola.lerTextoObrigatorio("Novo planeta: ");

        if (sistema.editarColonia(id, novoNome, novoPlaneta)) {
            System.out.println("Colónia atualizada com sucesso.");
        } else {
            System.out.println("Erro: colónia não encontrada ou nome já em uso.");
        }
        Consola.pausar();
    }

    private void removerColonia() {
        Consola.titulo("Remover Colónia");
        listarColonias();
        if (sistema.getColonias().isEmpty()) {
            return;
        }
        int id = Consola.lerInteiro("ID da colónia a remover: ");
        if (Consola.confirmar("Tem a certeza que deseja remover a colónia #" + id + "?")) {
            if (sistema.removerColonia(id)) {
                System.out.println("Colónia removida com sucesso.");
            } else {
                System.out.println("Erro: a colónia não existe ou ainda tem habitantes/missões associadas.");
            }
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    // mostra as stats gerais do sistema
    private void monitorizarEstatisticas() {
        Consola.titulo("Estatísticas Globais e Progresso");
        int totalAdmins = 0;
        int totalGestores = 0;
        int totalCientistas = 0;
        int totalEngenheiros = 0;
        int totalExploradores = 0;

        for (User u : sistema.getUsers()) {
            if (u instanceof Admin) {
                totalAdmins++;
            } else if (u instanceof GestorColonia) {
                totalGestores++;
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
        System.out.println("  Gestores:        " + totalGestores);
        System.out.println("  Habitantes:      " + totalHabitantes
                + " (Cientistas: " + totalCientistas
                + ", Engenheiros: " + totalEngenheiros
                + ", Exploradores: " + totalExploradores + ")");
        System.out.println();
        System.out.println("Colónias, Missões e Descobertas:");
        System.out.println("  Colónias registadas: " + sistema.getColonias().size());
        System.out.println("  Missões planeadas:   " + sistema.getTotalMissoesPorEstado(EstadoMissao.PLANEADA));
        System.out.println("  Missões em curso:    " + sistema.getTotalMissoesPorEstado(EstadoMissao.EM_CURSO));
        System.out.println("  Missões concluídas:  " + sistema.getTotalMissoesPorEstado(EstadoMissao.CONCLUIDA));
        System.out.println("  Descobertas totais:  " + sistema.getDescobertas().size());
        Consola.pausar();
    }
}