package frontend;

import backend.modelos.User;

/**
 * Menu de interação em modo de texto para Gestores de Colónia.
 * Recebe User para compatibilidade enquanto GestorColonia está em desenvolvimento no backend.
 */
public class MenuGestor {
    private final User gestor;

    public MenuGestor(User gestor) {
        this.gestor = gestor;
    }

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
        String designacao = Consola.lerTextoObrigatorio("Designação da missão: ");
        String objetivo = Consola.lerTextoObrigatorio("Objetivo: ");

        // TODO: Instanciar Missao no backend associando este gestor e guardar no sistema.
        System.out.println("Dados recolhidos: \"" + designacao + "\" (" + objetivo + ").");
        System.out.println("Nota: aguarda implementação das classes Missao e GestorColonia no backend.");
        Consola.pausar();
    }

    /**
     * Submenu de gestão de missões e respetivos participantes.
     * Usa ciclo do-while para permitir várias ações antes de voltar ao menu principal.
     */
    private void gerirMissoes() {
        int opcao;
        do {
            Consola.titulo("Gerir Missões");
            System.out.println("1. Adicionar participante a uma missão");
            System.out.println("2. Remover participante de uma missão");
            System.out.println("3. Atualizar estado da missão");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 3);

            switch (opcao) {
                case 1 -> adicionarParticipanteMissao();
                case 2 -> removerParticipanteMissao();
                case 3 -> atualizarEstadoMissao();
                case 0 -> {
                    // Volta ao menu principal do gestor.
                }
            }
        } while (opcao != 0);
    }

    private void adicionarParticipanteMissao() {
        Consola.titulo("Adicionar Participante à Missão");
        int idMissao = Consola.lerInteiro("ID da missão: ");
        int idHabitante = Consola.lerInteiro("ID do habitante a adicionar: ");

        // TODO: Procurar Missao e Habitante no backend e chamar missao.adicionarParticipante(habitante).
        System.out.println("Pré-visualização: adicionar habitante #" + idHabitante + " à missão #" + idMissao + ".");
        System.out.println("Em desenvolvimento: integração pendente com a classe Missao.");
        Consola.pausar();
    }

    private void removerParticipanteMissao() {
        Consola.titulo("Remover Participante da Missão");
        int idMissao = Consola.lerInteiro("ID da missão: ");
        int idHabitante = Consola.lerInteiro("ID do habitante a remover: ");

        if (Consola.confirmar("Remover habitante #" + idHabitante + " da missão #" + idMissao + "?")) {
            // TODO: Procurar Missao e Habitante no backend e chamar missao.removerParticipante(habitante).
            System.out.println("Em desenvolvimento: remoção pendente de ligação com Missao.");
        } else {
            System.out.println("Operação cancelada.");
        }
        Consola.pausar();
    }

    private void atualizarEstadoMissao() {
        Consola.titulo("Atualizar Estado da Missão");
        int idMissao = Consola.lerInteiro("ID da missão: ");

        System.out.println("Escolha o novo estado:");
        System.out.println("1. Planeada");
        System.out.println("2. Em curso");
        System.out.println("3. Concluída");
        System.out.println("0. Cancelar");
        int escolha = Consola.lerOpcao("Opção: ", 0, 3);
        if (escolha == 0) {
            return;
        }

        String estadoTexto = switch (escolha) {
            case 1 -> "Planeada";
            case 2 -> "Em curso";
            default -> "Concluída";
        };

        // TODO: Mapear escolha para EstadoMissao no backend e atualizar a missão correspondente.
        System.out.println("Pré-visualização: missão #" + idMissao + " -> estado \"" + estadoTexto + "\".");
        System.out.println("Em desenvolvimento: atualização será ligada à classe Missao.");
        Consola.pausar();
    }

    private void registarDescoberta() {
        Consola.titulo("Registar Descoberta");
        String tipo = Consola.lerTextoObrigatorio("Tipo de descoberta: ");
        String data = Consola.lerTextoObrigatorio("Data (ex: 2026-12-02): ");
        String descricao = Consola.lerTextoObrigatorio("Descrição: ");

        // TODO: Selecionar missão + habitante responsável e criar Descoberta no backend.
        System.out.println("Descoberta registada (pré-visualização): [" + data + "] " + tipo + " - " + descricao);
        System.out.println("Nota: aguarda implementação da classe Descoberta no backend.");
        Consola.pausar();
    }

    /**
     * Submenu para acompanhar o estado e os detalhes das missões supervisionadas.
     */
    private void acompanharProgresso() {
        int opcao;
        do {
            Consola.titulo("Progresso e Estado das Missões");
            System.out.println("1. Listar todas as missões");
            System.out.println("2. Filtrar missões por estado");
            System.out.println("3. Ver detalhes de uma missão");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 3);

            switch (opcao) {
                case 1 -> {
                    // TODO: Listar todas as missões associadas a este gestor no backend.
                    System.out.println("Em desenvolvimento: listagem de missões aguarda ligação ao backend.");
                    Consola.pausar();
                }
                case 2 -> {
                    System.out.println("Filtrar por: 1. Planeada | 2. Em curso | 3. Concluída");
                    int filtro = Consola.lerOpcao("Estado: ", 1, 3);
                    // TODO: Filtrar missões do gestor pelo EstadoMissao selecionado.
                    System.out.println("Em desenvolvimento: filtro (opção " + filtro + ") aguarda ligação ao backend.");
                    Consola.pausar();
                }
                case 3 -> {
                    int idMissao = Consola.lerInteiro("ID da missão: ");
                    // TODO: Mostrar detalhes completos, participantes e descobertas da missão.
                    System.out.println("Em desenvolvimento: detalhes da missão #" + idMissao + " aguardam ligação ao backend.");
                    Consola.pausar();
                }
                case 0 -> {
                    // Volta ao menu principal do gestor.
                }
            }
        } while (opcao != 0);
    }
}
