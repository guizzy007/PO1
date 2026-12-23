package frontend;

import backend.SistemaColonias;
import backend.modelos.Colonia;
import backend.modelos.Descoberta;
import backend.modelos.EstadoMissao;
import backend.modelos.GestorColonia;
import backend.modelos.Habitante;
import backend.modelos.Missao;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

// menu para os gestores de colonia
public class MenuGestor implements Menu {
    private final GestorColonia gestor;
    private final SistemaColonias sistema;

    public MenuGestor(GestorColonia gestor, SistemaColonias sistema) {
        this.gestor = gestor;
        this.sistema = sistema;
    }

    @Override
    public void mostrar() {
        int opcao;
        do {
            Consola.titulo("Menu Gestor de Colónia - " + gestor.getNomeCompleto());
            System.out.println("1. Criar missão");
            System.out.println("2. Gerir missões e participantes");
            System.out.println("3. Registar descoberta");
            System.out.println("4. Acompanhar progresso e estado das missões");
            System.out.println("0. Terminar sessão");

            opcao = Consola.lerOpcao("Opção: ", 0, 4);

            switch (opcao) {
                case 1 -> criarMissao();
                case 2 -> gerirMissoes();
                case 3 -> registarDescoberta();
                case 4 -> acompanharProgresso();
                case 0 -> System.out.println("Sessão terminada.");
            }
        } while (opcao != 0);
    }

    private void criarMissao() {
        Consola.titulo("Criar Missão");
        Colonia colonia = gestor.getColoniaGerida();
        if (colonia == null) {
            System.out.println("Erro: ainda não tem uma colónia atribuída. Peça a um Administrador para lhe associar uma.");
            Consola.pausar();
            return;
        }

        String designacao = Consola.lerTextoObrigatorio("Designação da missão: ");
        String objetivo = Consola.lerTextoObrigatorio("Objetivo: ");

        Missao nova = sistema.criarMissao(designacao, objetivo, gestor, colonia);
        if (nova != null) {
            System.out.println("Missão criada com sucesso (ID " + nova.getId() + ").");
        } else {
            System.out.println("Erro: já existe uma missão com essa designação ou os dados são inválidos.");
        }
        Consola.pausar();
    }

    // submenu pra gerir missoes e equipa
    private void gerirMissoes() {
        int opcao;
        do {
            Consola.titulo("Gerir Missões");
            System.out.println("1. Adicionar participante a uma missão");
            System.out.println("2. Remover participante de uma missão");
            System.out.println("3. Avançar estado da missão");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 3);

            switch (opcao) {
                case 1 -> adicionarParticipanteMissao();
                case 2 -> removerParticipanteMissao();
                case 3 -> avancarEstadoMissao();
                case 0 -> {
                    // volta ao menu do gestor
                }
            }
        } while (opcao != 0);
    }

    private void adicionarParticipanteMissao() {
        Consola.titulo("Adicionar Participante à Missão");
        if (!listarMissoesDoGestor()) {
            Consola.pausar();
            return;
        }

        int idMissao = Consola.lerInteiro("ID da missão: ");
        Missao missao = procurarMissaoDoGestor(idMissao);
        if (missao == null) {
            System.out.println("Erro: missão não encontrada ou não supervisionada por si.");
            Consola.pausar();
            return;
        }

        List<Habitante> habitantesColonia = missao.getColoniaAssociada().getHabitantes();
        if (habitantesColonia.isEmpty()) {
            System.out.println("Não existem habitantes nesta colónia.");
            Consola.pausar();
            return;
        }

        System.out.println("Habitantes da colónia " + missao.getColoniaAssociada().getNome() + ":");
        for (Habitante h : habitantesColonia) {
            System.out.println("  ID " + h.getId() + " - " + h.getNomeCompleto() + " (" + h.getProfissao() + ")");
        }

        int idHabitante = Consola.lerInteiro("ID do habitante a adicionar: ");
        if (sistema.adicionarParticipanteMissao(idMissao, idHabitante)) {
            System.out.println("Participante adicionado com sucesso.");
        } else {
            System.out.println("Erro: não foi possível adicionar (verifique se a missão está concluída ou se o habitante já pertence à equipa).");
        }
        Consola.pausar();
    }

    private void removerParticipanteMissao() {
        Consola.titulo("Remover Participante da Missão");
        if (!listarMissoesDoGestor()) {
            Consola.pausar();
            return;
        }

        int idMissao = Consola.lerInteiro("ID da missão: ");
        Missao missao = procurarMissaoDoGestor(idMissao);
        if (missao == null) {
            System.out.println("Erro: missão não encontrada ou não supervisionada por si.");
            Consola.pausar();
            return;
        }

        if (missao.getEquipa().isEmpty()) {
            System.out.println("Esta missão não tem participantes.");
            Consola.pausar();
            return;
        }

        System.out.println("Equipa atual:");
        for (Habitante h : missao.getEquipa()) {
            System.out.println("  ID " + h.getId() + " - " + h.getNomeCompleto());
        }

        int idHabitante = Consola.lerInteiro("ID do habitante a remover: ");
        if (Consola.confirmar("Remover habitante #" + idHabitante + " da missão #" + idMissao + "?")) {
            if (sistema.removerParticipanteMissao(idMissao, idHabitante)) {
                System.out.println("Participante removido com sucesso.");
            } else {
                System.out.println("Erro: não foi possível remover (verifique se a missão está concluída ou se o habitante pertence à equipa).");
            }
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    private void avancarEstadoMissao() {
        Consola.titulo("Avançar Estado da Missão");
        if (!listarMissoesDoGestor()) {
            Consola.pausar();
            return;
        }

        int idMissao = Consola.lerInteiro("ID da missão: ");
        Missao missao = procurarMissaoDoGestor(idMissao);
        if (missao == null) {
            System.out.println("Erro: missão não encontrada ou não supervisionada por si.");
            Consola.pausar();
            return;
        }

        if (sistema.avancarEstadoMissao(idMissao)) {
            System.out.println("Estado atualizado para: " + missao.getEstado());
        } else {
            System.out.println("Erro: a missão já se encontra concluída.");
        }
        Consola.pausar();
    }

    private void registarDescoberta() {
        Consola.titulo("Registar Descoberta");
        if (!listarMissoesDoGestor()) {
            Consola.pausar();
            return;
        }

        int idMissao = Consola.lerInteiro("ID da missão: ");
        Missao missao = procurarMissaoDoGestor(idMissao);
        if (missao == null) {
            System.out.println("Erro: missão não encontrada ou não supervisionada por si.");
            Consola.pausar();
            return;
        }

        if (missao.getEquipa().isEmpty()) {
            System.out.println("Erro: adicione primeiro pelo menos um participante à missão.");
            Consola.pausar();
            return;
        }

        System.out.println("Equipa da missão:");
        for (Habitante h : missao.getEquipa()) {
            System.out.println("  ID " + h.getId() + " - " + h.getNomeCompleto());
        }
        int idHabitante = Consola.lerInteiro("ID do habitante responsável: ");

        String tipo = Consola.lerTextoObrigatorio("Tipo de descoberta: ");
        LocalDate data = lerData("Data (AAAA-MM-DD, ex: 2026-12-23): ");
        String descricao = Consola.lerTextoObrigatorio("Descrição: ");

        if (sistema.registarDescoberta(idMissao, idHabitante, tipo, data, descricao)) {
            System.out.println("Descoberta registada com sucesso.");
        } else {
            System.out.println("Erro: verifique se o habitante pertence à equipa desta missão.");
        }
        Consola.pausar();
    }

    // submenu pra ver progresso das missoes
    private void acompanharProgresso() {
        int opcao;
        do {
            Consola.titulo("Progresso e Estado das Missões");
            System.out.println("1. Listar todas as minhas missões");
            System.out.println("2. Filtrar missões por estado");
            System.out.println("3. Ver detalhes de uma missão");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 3);

            switch (opcao) {
                case 1 -> {
                    listarMissoesDoGestor();
                    Consola.pausar();
                }
                case 2 -> {
                    System.out.println("Filtrar por: 1. Planeada | 2. Em curso | 3. Concluída");
                    int filtro = Consola.lerOpcao("Estado: ", 1, 3);
                    EstadoMissao estado = switch (filtro) {
                        case 1 -> EstadoMissao.PLANEADA;
                        case 2 -> EstadoMissao.EM_CURSO;
                        default -> EstadoMissao.CONCLUIDA;
                    };
                    boolean encontrou = false;
                    for (Missao m : gestor.getMissoesSupervisionadas()) {
                        if (m.getEstado() == estado) {
                            System.out.println(m);
                            encontrou = true;
                        }
                    }
                    if (!encontrou) {
                        System.out.println("Nenhuma missão encontrada no estado: " + estado);
                    }
                    Consola.pausar();
                }
                case 3 -> {
                    if (!listarMissoesDoGestor()) {
                        Consola.pausar();
                        break;
                    }
                    int idMissao = Consola.lerInteiro("ID da missão: ");
                    Missao missao = procurarMissaoDoGestor(idMissao);
                    if (missao == null) {
                        System.out.println("Erro: missão não encontrada ou não supervisionada por si.");
                    } else {
                        System.out.println(missao);
                        System.out.println("Objetivo: " + missao.getObjetivo());
                        List<Descoberta> descobertas = sistema.getDescobertasDaMissao(idMissao);
                        System.out.println("Descobertas registadas (" + descobertas.size() + "):");
                        for (Descoberta d : descobertas) {
                            System.out.println("  " + d);
                        }
                    }
                    Consola.pausar();
                }
                case 0 -> {
                    // volta ao menu do gestor
                }
            }
        } while (opcao != 0);
    }

    private boolean listarMissoesDoGestor() {
        List<Missao> missoes = gestor.getMissoesSupervisionadas();
        if (missoes.isEmpty()) {
            System.out.println("Não tem missões supervisionadas registadas.");
            return false;
        }
        for (Missao m : missoes) {
            System.out.println(m);
        }
        return true;
    }

    private Missao procurarMissaoDoGestor(int idMissao) {
        for (Missao m : gestor.getMissoesSupervisionadas()) {
            if (m.getId() == idMissao) {
                return m;
            }
        }
        return null;
    }

    private LocalDate lerData(String prompt) {
        while (true) {
            String entrada = Consola.lerTextoObrigatorio(prompt);
            try {
                return LocalDate.parse(entrada);
            } catch (DateTimeParseException e) {
                System.out.println("Erro: formato inválido. Use AAAA-MM-DD (ex: 2026-12-23).");
            }
        }
    }
}