package frontend;

import backend.modelos.Cientista;
import backend.modelos.Engenheiro;
import backend.modelos.Habitante;
import backend.modelos.User;
import java.util.ArrayList;

/**
 * Menu de interação em modo de texto para utilizadores do tipo Habitante.
 */
public class MenuHabitante {
    private final Habitante habitante;
    private final ArrayList<User> utilizadores;

    public MenuHabitante(Habitante habitante, ArrayList<User> utilizadores) {
        this.habitante = habitante;
        this.utilizadores = utilizadores;
    }

    public void mostrar() {
        int opcao;
        do {
            Consola.titulo("Menu Habitante - " + habitante.getNomeCompleto());
            System.out.println("1. Ver dados pessoais");
            System.out.println("2. Editar dados pessoais");
            System.out.println("3. Ver missões em que participa");
            System.out.println("4. Consultar estatísticas pessoais");
            System.out.println("0. Terminar sessão");

            opcao = Consola.lerOpcao("Opção: ", 0, 4);

            switch (opcao) {
                case 1 -> verDadosPessoais();
                case 2 -> editarDadosPessoais();
                case 3 -> verMissoes();
                case 4 -> consultarEstatisticas();
                case 0 -> System.out.println("Sessão terminada.");
            }
        } while (opcao != 0);
    }

    private void verDadosPessoais() {
        Consola.titulo("Os Meus Dados");
        System.out.println(habitante);
        Consola.pausar();
    }

    private void editarDadosPessoais() {
        Consola.titulo("Editar Dados Pessoais");
        System.out.println("1. Alterar nome completo");
        System.out.println("2. Alterar email institucional");
        System.out.println("3. Alterar palavra-passe");
        if (habitante instanceof Cientista) {
            System.out.println("4. Alterar área científica");
        } else if (habitante instanceof Engenheiro) {
            System.out.println("4. Alterar especialidade técnica");
        }
        System.out.println("0. Voltar");

        int maxOpcao = (habitante instanceof Cientista || habitante instanceof Engenheiro) ? 4 : 3;
        int opcao = Consola.lerOpcao("Opção: ", 0, maxOpcao);

        switch (opcao) {
            case 1 -> {
                String novoNome = Consola.lerTextoObrigatorio("Novo nome completo: ");
                habitante.setNomeCompleto(novoNome);
                System.out.println("Nome atualizado com sucesso.");
            }
            case 2 -> {
                String novoEmail = Consola.lerEmail("Novo email institucional: ");
                if (Main.emailEmUso(utilizadores, novoEmail, habitante)) {
                    System.out.println("Erro: já existe outro utilizador com esse email.");
                } else {
                    habitante.setEmail(novoEmail);
                    System.out.println("Email atualizado com sucesso.");
                }
            }
            case 3 -> {
                String atual = Consola.lerTextoObrigatorio("Palavra-passe atual: ");
                if (!habitante.confirmarPass(atual)) {
                    System.out.println("Erro: palavra-passe atual incorreta.");
                } else {
                    String novaPass = Consola.lerTextoObrigatorio("Nova palavra-passe: ");
                    habitante.setPass(novaPass);
                    System.out.println("Palavra-passe atualizada com sucesso.");
                }
            }
            case 4 -> editarAtributoEspecifico();
            case 0 -> {
                return;
            }
        }
        Consola.pausar();
    }

    private void editarAtributoEspecifico() {
        if (habitante instanceof Cientista cientista) {
            String novaArea = Consola.lerTextoObrigatorio("Nova área científica: ");
            cientista.setAreaCientifica(novaArea);
            System.out.println("Área científica atualizada com sucesso.");
        } else if (habitante instanceof Engenheiro engenheiro) {
            String novaEspecialidade = Consola.lerTextoObrigatorio("Nova especialidade técnica: ");
            engenheiro.setEspecialidade(novaEspecialidade);
            System.out.println("Especialidade atualizada com sucesso.");
        }
    }

    /**
     * Submenu para o habitante consultar as missões em que participa.
     */
    private void verMissoes() {
        int opcao;
        do {
            Consola.titulo("As Minhas Missões");
            System.out.println("1. Listar todas as minhas missões");
            System.out.println("2. Ver missões em curso");
            System.out.println("3. Ver missões concluídas");
            System.out.println("0. Voltar");

            opcao = Consola.lerOpcao("Opção: ", 0, 3);

            switch (opcao) {
                case 1 -> {
                    // TODO: Filtrar a lista global de missões onde 'habitante' é participante.
                    System.out.println("Ainda não existem missões ligadas ao backend.");
                    Consola.pausar();
                }
                case 2 -> {
                    // TODO: Mostrar apenas missões em curso onde 'habitante' participa.
                    System.out.println("Em desenvolvimento: filtro de missões em curso aguarda ligação ao backend.");
                    Consola.pausar();
                }
                case 3 -> {
                    // TODO: Mostrar apenas missões concluídas onde 'habitante' participou.
                    System.out.println("Em desenvolvimento: filtro de missões concluídas aguarda ligação ao backend.");
                    Consola.pausar();
                }
                case 0 -> {
                    // Volta ao menu principal do habitante.
                }
            }
        } while (opcao != 0);
    }

    /**
     * Apresenta um resumo das estatísticas individuais do habitante.
     */
    private void consultarEstatisticas() {
        Consola.titulo("Estatísticas Pessoais");
        // TODO: Calcular automaticamente a partir das classes Missao e Descoberta no backend.
        System.out.println("Missões planeadas:      0 (aguarda integração com Missao)");
        System.out.println("Missões em curso:       0 (aguarda integração com Missao)");
        System.out.println("Missões concluídas:     0 (aguarda integração com Missao)");
        System.out.println("Descobertas registadas: 0 (aguarda integração com Descoberta)");
        Consola.pausar();
    }
}
