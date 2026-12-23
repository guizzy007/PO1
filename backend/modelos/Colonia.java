package backend.modelos;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.io.Serializable;

public class Colonia implements Serializable, Ids, ComEstatisticas {
    private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1); //gerar ids auto

    private final int id;
    private String nome;
    private String planeta;
    private List<Habitante> habitantes;
    private List<Missao> missoes;

    public Colonia(String nome, String planeta) {
        if (nome == null || nome.isBlank() || planeta == null || planeta.isBlank()) {
            throw new IllegalArgumentException("O nome da colónia e o planeta são obrigatórios.");
        }
        this.id = PROXIMO_ID.getAndIncrement();
        this.nome = nome;
        this.planeta = planeta;
        this.habitantes = new ArrayList<>();
        this.missoes = new ArrayList<>();
    }

    public static void atualizarProximoId(int maiorId) { // repõe o contador após ler os dados do ficheiro para não repetir IDs
        if (maiorId >= PROXIMO_ID.get()) {
            PROXIMO_ID.set(maiorId + 1);
        }
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPlaneta() {
        return planeta;
    }

    public void setPlaneta(String planeta) {
        this.planeta = planeta;
    }

    public List<Habitante> getHabitantes() {
        return habitantes;
    }

    public void adicionarHabitante(Habitante habitante) {
      if (habitante != null && !habitantes.contains(habitante)) {
            habitantes.add(habitante);
            if (habitante.getColonia() != this) {
                habitante.setColonia(this);
            }
        }
    }

    public void removerHabitante(Habitante habitante) {
      if (habitantes.remove(habitante) && habitante.getColonia() == this) {
            habitante.setColonia(null);
        }
    }

    public List<Missao> getMissoes() {
        return missoes;
    }

    public void adicionarMissao(Missao missao) {
        if (missao != null && !missoes.contains(missao)) {
            missoes.add(missao);
        }
    }

    public void removerMissao(Missao missao) {
        missoes.remove(missao);
    }

    public int getNumeroMissoesConcluidas() {
        int concluidas = 0;
        for (Missao m : missoes) {
            if (m.isConcluida()) {
                concluidas++;
            }
        }
        return concluidas;
    }

    @Override
    public String obterResumoEstatisticas() {
        return "Habitantes: " + habitantes.size()
                + " | Missões: " + missoes.size()
                + " | Missões Concluídas: " + getNumeroMissoesConcluidas();
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Planeta: " + planeta + " | Habitantes: " + habitantes.size() + " | Missões: " + missoes.size() + " | Missões Concluídas: " + getNumeroMissoesConcluidas();
    }
}