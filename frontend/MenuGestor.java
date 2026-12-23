package frontend;

import backend.modelos.User;

// menu para os gestores de colonia
public class MenuGestor implements Menu {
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

        // todo: criar missao no backend com este gestor
        System.out.println("Dados recolhidos: \"" + designacao + "\" (" + objetivo + ").");
        System.out.println("Nota: aguarda implementação das classes Missao e GestorColonia no backend.");
        Consola.pausar();
    }

    // submenu pra gerir missoes e equipa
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
                    // volta ao menu do gestor
                }
            }
        } while (opcao != 0);
    }

    private void adicionarParticipanteMissao() {
        Consola.titulo("Adicionar Participante à Missão");
        int idMissao = Consola.lerInteiro("ID da missão: ");
        int idHabitante = Consola.lerInteiro("ID do habitante a adicionar: ");

        // todo: procurar missao e habitante e adicionar a equipa
        System.out.println("Pré-visualização: adicionar habitante #" + idHabitante + " à missão #" + idMissao + ".");
        System.out.println("Em desenvolvimento: integração pendente com a classe Missao.");
        Consola.pausar();
    }

    private void removerParticipanteMissao() {
        Consola.titulo("Remover Participante da Missão");
        int idMissao = Consola.lerInteiro("ID da missão: ");
        int idHabitante = Consola.lerInteiro("ID do habitante a remover: ");

        if (Consola.confirmar("Remover habitante #" + idHabitante + " da missão #" + idMissao + "?")) {
            // todo: tirar habitante da missao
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

        // todo: mudar o estado da missao no backend
        System.out.println("Pré-visualização: missão #" + idMissao + " -> estado \"" + estadoTexto + "\".");
        System.out.println("Em desenvolvimento: atualização será ligada à classe Missao.");
        Consola.pausar();
    }

    private void registarDescoberta() {
        Consola.titulo("Registar Descoberta");
        String tipo = Consola.lerTextoObrigatorio("Tipo de descoberta: ");
        String data = Consola.lerTextoObrigatorio("Data (ex: 2026-12-02): ");
        String descricao = Consola.lerTextoObrigatorio("Descrição: ");

        // todo: escolher missao e habitante pra registar descoberta
        System.out.println("Descoberta registada (pré-visualização): [" + data + "] " + tipo + " - " + descricao);
        System.out.println("Nota: aguarda implementação da classe Descoberta no backend.");
        Consola.pausar();
    }

    // submenu pra ver progresso das missoes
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
                    // todo: listar as missoes deste gestor
                    System.out.println("Em desenvolvimento: listagem de missões aguarda ligação ao backend.");
                    Consola.pausar();
                }
                case 2 -> {
                    System.out.println("Filtrar por: 1. Planeada | 2. Em curso | 3. Concluída");
                    int filtro = Consola.lerOpcao("Estado: ", 1, 3);
                    // todo: filtrar missoes pelo estado
                    System.out.println("Em desenvolvimento: filtro (opção " + filtro + ") aguarda ligação ao backend.");
                    Consola.pausar();
                }
                case 3 -> {
                    int idMissao = Consola.lerInteiro("ID da missão: ");
                    // todo: mostrar detalhes, equipa e descobertas da missao
                    System.out.println("Em desenvolvimento: detalhes da missão #" + idMissao + " aguardam ligação ao backend.");
                    Consola.pausar();
                }
                case 0 -> {
                    // volta ao menu do gestor
                }
            }
        } while (opcao != 0);
    }
}
