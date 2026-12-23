package frontend;

import backend.SistemaColonias;
import backend.modelos.Cientista;
import backend.modelos.Engenheiro;
import backend.modelos.EstadoMissao;
import backend.modelos.Habitante;
import backend.modelos.Missao;
import java.util.List;

// menu para os habitantes
public class MenuHabitante implements Menu {
    private final Habitante habitante;
    private final SistemaColonias sistema;

    public MenuHabitante(Habitante habitante, SistemaColonias sistema) {
        this.habitante = habitante;
        this.sistema = sistema;
    }

    @Override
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
                sistema.editarDadosHabitante(habitante, novoNome, null, null);
                System.out.println("Nome atualizado com sucesso.");
            }
            case 2 -> {
                String novoEmail = Consola.lerEmail("Novo email institucional: ");
                if (sistema.editarDadosHabitante(habitante, null, novoEmail, null)) {
                    System.out.println("Email atualizado com sucesso.");
                } else {
                    System.out.println("Erro: já existe outro utilizador com esse email.");
                }
            }
            case 3 -> {
                String atual = Consola.lerTextoObrigatorio("Palavra-passe atual: ");
                if (!habitante.confirmarPass(atual)) {
                    System.out.println("Erro: palavra-passe atual incorreta.");
                } else {
                    String novaPass = Consola.lerTextoObrigatorio("Nova palavra-passe: ");
                    sistema.editarDadosHabitante(habitante, null, null, novaPass);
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

    // submenu pra ver as missoes onde participa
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
                    listarMissoes(null);
                    Consola.pausar();
                }
                case 2 -> {
                    listarMissoes(EstadoMissao.EM_CURSO);
                    Consola.pausar();
                }
                case 3 -> {
                    listarMissoes(EstadoMissao.CONCLUIDA);
                    Consola.pausar();
                }
                case 0 -> {
                    // volta ao menu do habitante
                }
            }
        } while (opcao != 0);
    }

    private void listarMissoes(EstadoMissao filtro) {
        List<Missao> minhasMissoes = sistema.getMissoesDoHabitante(habitante);
        boolean encontrou = false;
        for (Missao m : minhasMissoes) {
            if (filtro == null || m.getEstado() == filtro) {
                System.out.println(m);
                encontrou = true;
            }
        }
        if (!encontrou) {
            if (filtro == null) {
                System.out.println("Ainda não participa em nenhuma missão.");
            } else {
                System.out.println("Nenhuma missão encontrada no estado: " + filtro);
            }
        }
    }

    // mostra stats pessoais do habitante
    private void consultarEstatisticas() {
        Consola.titulo("Estatísticas Pessoais");
        List<Missao> minhasMissoes = sistema.getMissoesDoHabitante(habitante);
        int planeadas = 0;
        int emCurso = 0;
        int concluidas = 0;

        for (Missao m : minhasMissoes) {
            if (m.getEstado() == EstadoMissao.PLANEADA) {
                planeadas++;
            } else if (m.getEstado() == EstadoMissao.EM_CURSO) {
                emCurso++;
            } else if (m.getEstado() == EstadoMissao.CONCLUIDA) {
                concluidas++;
            }
        }

        System.out.println("Missões planeadas:      " + planeadas);
        System.out.println("Missões em curso:       " + emCurso);
        System.out.println("Missões concluídas:     " + concluidas);
        System.out.println("Descobertas registadas: " + habitante.getNumeroDescobertasRegistadas());
        Consola.pausar();
    }
}