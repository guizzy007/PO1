package backend;

import backend.modelos.*;
import java.time.LocalDate; //para termos as datas
import java.util.List;

public interface IGestaoSistema {
    // autenticar e procurar
    User autenticar(String email, String pass);
    User procurarUserPorId(int id);
    Colonia procurarColoniaPorId(int id);
    Missao procurarMissaoPorId(int id);

    //  cenas do Admin
    boolean criarColonia(String nome, String planeta);
    boolean editarColonia(int idColonia, String novoNome, String novoPlaneta);
    boolean removerColonia(int idColonia);
    boolean registarHabitante(Habitante novoHabitante);
    boolean registarGestor(GestorColonia novoGestor);
    boolean associarGestorAColonia(int idGestor, int idColonia);
    boolean removerUser(int idUser);

    // cenas do Gestor
    Missao criarMissao(String designacao, String objetivo, GestorColonia gestor, Colonia colonia);
    boolean adicionarParticipanteMissao(int idMissao, int idHabitante);
    boolean removerParticipanteMissao(int idMissao, int idHabitante);
    boolean avancarEstadoMissao(int idMissao);
    boolean registarDescoberta(int idMissao, int idHabitante, String tipo, LocalDate data, String descricao);

    boolean editarDadosHabitante(Habitante h, String novoNome, String novoEmail, String novaPass);

    // listar coisas e stats
    List<User> getUsers();
    List<Colonia> getColonias();
    List<Missao> getMissoes();
    List<Descoberta> getDescobertas();
    List<Habitante> getHabitantes();
    List<GestorColonia> getGestores();
    List<Missao> getMissoesDoHabitante(Habitante h);
    List<Descoberta> getDescobertasDaMissao(int idMissao);
    int getTotalMissoesPorEstado(EstadoMissao estado);
}