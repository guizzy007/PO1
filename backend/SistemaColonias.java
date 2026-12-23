package backend;

import backend.modelos.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaColonias implements Serializable, IGestaoSistema {
    private List<User> users;
    private List<Colonia> colonias;
    private List<Missao> missoes;
    private List<Descoberta> descobertas;

    public SistemaColonias() {
        this.users = new ArrayList<>();
        this.colonias = new ArrayList<>();
        this.missoes = new ArrayList<>();
        this.descobertas = new ArrayList<>();
        inicializarAdmin();
    }

    private void inicializarAdmin() {
        Admin admin = new Admin("João Cruz", "joao@gmail.com", "6767");    //poe os admins no sistema
        users.add(admin);
    }

    // ids 

    private <T extends Ids> T procurarPorId(List<T> lista, int id) {
        for (int i = 0; i < lista.size(); i++) {
            T item = lista.get(i);
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    private int obterMaiorId(List<? extends Ids> lista) {
        int max = 0;
        for (int i = 0; i < lista.size(); i++) {
            Ids item = lista.get(i);
            if (item.getId() > max) {
                max = item.getId();
            }
        }
        return max;
    }

    public void reporContadoresIds() {      //para o contador de ids n repetir, repoe o contador para o maior id + 1
        User.atualizarProximoId(obterMaiorId(users));
        Colonia.atualizarProximoId(obterMaiorId(colonias));
        Missao.atualizarProximoId(obterMaiorId(missoes));
        Descoberta.atualizarProximoId(obterMaiorId(descobertas));
    }

    // autenticacao e searchs

    @Override //confirma email e pass dos users
    public User autenticar(String email, String pass) {
        if (email == null || pass == null) {
            return null;
        }
        String emailLimpo = email.trim();
        for (int i = 0; i < users.size(); i++) {
            User utilizador = users.get(i);
            if (utilizador.getEmail().equalsIgnoreCase(emailLimpo) && utilizador.confirmarPass(pass)) {
                return utilizador;
            }
        }
        return null;
    }

    public boolean emailJaExiste(String email, User ignorar) {
        if (email == null) {
            return false;
        }
        String emailLimpo = email.trim();
        for (int i = 0; i < users.size(); i++) {
            User utilizador = users.get(i);
            if (utilizador != ignorar && utilizador.getEmail().equalsIgnoreCase(emailLimpo)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public User procurarUserPorId(int id) {
        return procurarPorId(users, id);
    }

    @Override
    public Colonia procurarColoniaPorId(int id) {
        return procurarPorId(colonias, id);
    }

    public Colonia procurarColoniaPorNome(String nome) {
        if (nome == null) {
            return null;
        }
        String nomeLimpo = nome.trim();
        for (int i = 0; i < colonias.size(); i++) {
            Colonia colonia = colonias.get(i);
            if (colonia.getNome().equalsIgnoreCase(nomeLimpo)) {
                return colonia;
            }
        }
        return null;
    }

    @Override
    public Missao procurarMissaoPorId(int id) {
        return procurarPorId(missoes, id);
    }

    // poderes do admin 

    @Override
    public boolean criarColonia(String nome, String planeta) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        if (planeta == null || planeta.trim().isEmpty()) {
            return false;
        }
        if (procurarColoniaPorNome(nome) != null) {
            return false; // nao deixa criar colonias repetidas
        }
        Colonia novaColonia = new Colonia(nome.trim(), planeta.trim());
        colonias.add(novaColonia);
        return true;
    }

    @Override
    public boolean editarColonia(int idColonia, String novoNome, String novoPlaneta) {
        Colonia colonia = procurarColoniaPorId(idColonia);
        if (colonia == null) {
            return false;
        }
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            String nomeLimpo = novoNome.trim();
            if (!nomeLimpo.equalsIgnoreCase(colonia.getNome())) {
                if (procurarColoniaPorNome(nomeLimpo) != null) {
                    return false;
                }
                colonia.setNome(nomeLimpo);
            }
        }
        if (novoPlaneta != null && !novoPlaneta.trim().isEmpty()) {
            colonia.setPlaneta(novoPlaneta.trim());
        }
        return true;
    }

    @Override
    public boolean removerColonia(int idColonia) {
        Colonia colonia = procurarColoniaPorId(idColonia);
        if (colonia == null) {
            return false;
        }
        if (!colonia.getHabitantes().isEmpty()) {
            return false;
        }
        if (!colonia.getMissoes().isEmpty()) {
            return false;
        }
        colonias.remove(colonia);
        return true;
    }

    @Override
    public boolean registarHabitante(Habitante novoHabitante) {
        if (novoHabitante == null) {
            return false;
        }
        if (emailJaExiste(novoHabitante.getEmail(), null)) {
            return false;
        }
        users.add(novoHabitante);
        if (novoHabitante.getColonia() != null) {
            novoHabitante.getColonia().adicionarHabitante(novoHabitante);
        }
        return true;
    }

    @Override
    public boolean registarGestor(GestorColonia novoGestor) {
        if (novoGestor == null) {
            return false;
        }
        if (emailJaExiste(novoGestor.getEmail(), null)) {
            return false;
        }
        users.add(novoGestor);
        return true;
    }

    @Override
    public boolean associarGestorAColonia(int idGestor, int idColonia) {
        User utilizador = procurarUserPorId(idGestor);
        Colonia colonia = procurarColoniaPorId(idColonia);
        if (utilizador == null || colonia == null) {
            return false;
        }
        if (!(utilizador instanceof GestorColonia)) {
            return false;
        }
        GestorColonia gestor = (GestorColonia) utilizador;
        gestor.setColoniaGerida(colonia);
        return true;
    }

    @Override
    public boolean removerUser(int idUser) {
        User utilizador = procurarUserPorId(idUser);
        if (utilizador == null) {
            return false;
        }
        if (utilizador instanceof Admin) { //para n apagar admini 
            return false;
        }
        if (utilizador instanceof Habitante) { //tira da colonia e das missoes
            Habitante habitante = (Habitante) utilizador;
            if (habitante.getColonia() != null) {
                habitante.getColonia().removerHabitante(habitante);
            }
            for (int i = 0; i < missoes.size(); i++) {
                Missao missao = missoes.get(i);
                missao.removerMembro(habitante);
            }
        }
        if (utilizador instanceof GestorColonia) { //sendo gestor, só sai se n tiver missoes supervisionadas
            GestorColonia gestor = (GestorColonia) utilizador;
            if (gestor.getNumeroMissoesSupervisionadas() > 0) {
                return false;
            }
        }
        users.remove(utilizador);
        return true;
    }

    //para o gestor

    @Override
    public Missao criarMissao(String designacao, String objetivo, GestorColonia gestor, Colonia colonia) {
        if (designacao == null || designacao.trim().isEmpty() || gestor == null || colonia == null) {
            return null;
        }
        String nome = designacao.trim();
        for (int i = 0; i < missoes.size(); i++) {
            Missao missao = missoes.get(i);
            if (missao.getDesignacao().equalsIgnoreCase(nome)) {
                return null;
            }
        }
        Missao novaMissao = new Missao(nome, objetivo, gestor, colonia);
        missoes.add(novaMissao);
        return novaMissao;
    }

    @Override
    public boolean adicionarParticipanteMissao(int idMissao, int idHabitante) {
        Missao missao = procurarMissaoPorId(idMissao);
        User utilizador = procurarUserPorId(idHabitante);

        if (missao == null || utilizador == null) {
            return false;
        }
        if (!(utilizador instanceof Habitante)) {
            return false;
        }
        if (missao.isConcluida()) {
            return false;
        }

        Habitante habitante = (Habitante) utilizador;
        if (habitante.getColonia() == null) {
            return false;
        }
        if (!habitante.getColonia().equals(missao.getColoniaAssociada())) {
            return false;
        }
        if (missao.getEquipa().contains(habitante)) {
            return false;
        }

        missao.adicionarMembro(habitante);
        return true;
    }

    @Override
    public boolean removerParticipanteMissao(int idMissao, int idHabitante) {
        Missao missao = procurarMissaoPorId(idMissao);
        User utilizador = procurarUserPorId(idHabitante);

        if (missao == null || utilizador == null) {
            return false;
        }
        if (!(utilizador instanceof Habitante)) {
            return false;
        }
        if (missao.isConcluida()) {
            return false;
        }

        Habitante habitante = (Habitante) utilizador;
        if (!missao.getEquipa().contains(habitante)) {
            return false;
        }

        missao.removerMembro(habitante);
        return true;
    }

    @Override
    public boolean avancarEstadoMissao(int idMissao) {
        Missao missao = procurarMissaoPorId(idMissao);
        if (missao == null) {
            return false;
        }
        if (missao.getEstado() == EstadoMissao.PLANEADA) {
            missao.setEstado(EstadoMissao.EM_CURSO);
            return true;
        } else if (missao.getEstado() == EstadoMissao.EM_CURSO) {
            missao.setEstado(EstadoMissao.CONCLUIDA);
            return true;
        }
        return false;
    }

    @Override
    public boolean registarDescoberta(int idMissao, int idHabitante, String tipo, LocalDate data, String descricao) {
        Missao missao = procurarMissaoPorId(idMissao);
        User utilizador = procurarUserPorId(idHabitante);

        if (missao == null || utilizador == null) {
            return false;
        }
        if (!(utilizador instanceof Habitante)) {
            return false;
        }

        Habitante habitante = (Habitante) utilizador;
        if (!missao.getEquipa().contains(habitante)) {
            return false;
        }

        Descoberta novaDescoberta = new Descoberta(missao, habitante, tipo, data, descricao);
        descobertas.add(novaDescoberta);
        return true;
    }

    // para o habitante

    @Override
    public boolean editarDadosHabitante(Habitante habitante, String novoNome, String novoEmail, String novaPass) {
        if (habitante == null) {
            return false;
        }
        if (novoEmail != null && !novoEmail.trim().isEmpty()) {
            String emailLimpo = novoEmail.trim();
            if (!emailLimpo.equalsIgnoreCase(habitante.getEmail())) {
                if (emailJaExiste(emailLimpo, habitante)) {
                    return false;
                }
                habitante.setEmail(emailLimpo);
            }
        }
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            habitante.setNomeCompleto(novoNome.trim());
        }
        if (novaPass != null && !novaPass.trim().isEmpty()) {
            habitante.setPass(novaPass);
        }
        return true;
    }

    // gets e stats 

    @Override
    public List<User> getUsers() {
        return users;
    }

    @Override
    public List<Colonia> getColonias() {
        return colonias;
    }

    @Override
    public List<Missao> getMissoes() {
        return missoes;
    }

    @Override
    public List<Descoberta> getDescobertas() {
        return descobertas;
    }

    @Override
    public List<Habitante> getHabitantes() {
        List<Habitante> listaHabitantes = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            User utilizador = users.get(i);
            if (utilizador instanceof Habitante) {
                Habitante habitante = (Habitante) utilizador;
                listaHabitantes.add(habitante);
            }
        }
        return listaHabitantes;
    }

    @Override
    public List<GestorColonia> getGestores() {
        List<GestorColonia> listaGestores = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            User utilizador = users.get(i);
            if (utilizador instanceof GestorColonia) {
                GestorColonia gestor = (GestorColonia) utilizador;
                listaGestores.add(gestor);
            }
        }
        return listaGestores;
    }

    @Override
    public List<Missao> getMissoesDoHabitante(Habitante habitante) {
        List<Missao> resultado = new ArrayList<>();
        for (int i = 0; i < missoes.size(); i++) {
            Missao missao = missoes.get(i);
            if (missao.getEquipa().contains(habitante)) {
                resultado.add(missao);
            }
        }
        return resultado;
    }

    @Override
    public List<Descoberta> getDescobertasDaMissao(int idMissao) {
        List<Descoberta> resultado = new ArrayList<>();
        for (int i = 0; i < descobertas.size(); i++) {
            Descoberta descoberta = descobertas.get(i);
            if (descoberta.getMissaoAssociada() != null && descoberta.getMissaoAssociada().getId() == idMissao) {
                resultado.add(descoberta);
            }
        }
        return resultado;
    }

    @Override
    public int getTotalMissoesPorEstado(EstadoMissao estado) {
        int total = 0;
        for (int i = 0; i < missoes.size(); i++) {
            Missao missao = missoes.get(i);
            if (missao.getEstado() == estado) {
                total++;
            }
        }
        return total;
    }
}