package backend.modelos;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;
import java.util.ArrayList;


public class Missao implements Serializable, Ids {
    private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1); //gerar ids auto

    private final int id;
    private String designacao;
    private String objetivo;
    private GestorColonia gestorResponsavel;
    private Colonia coloniaAssociada;
    private List<Habitante> equipa;
    private EstadoMissao estado;

    public Missao(String designacao, String objetivo, GestorColonia gestorResponsavel, Colonia coloniaAssociada) {
        this.id = PROXIMO_ID.getAndIncrement();
        this.designacao = designacao;
        this.objetivo = objetivo;
        this.gestorResponsavel = gestorResponsavel;
        this.coloniaAssociada = coloniaAssociada;
        this.equipa = new ArrayList<>();
        this.estado = EstadoMissao.PLANEADA; // comeca planeada

        if (gestorResponsavel != null) {
            gestorResponsavel.adicionarMissao(this);
        }

        if (coloniaAssociada != null) {
            coloniaAssociada.adicionarMissao(this);
        }
    }

    public static void atualizarProximoId(int maiorId) { // repõe o contador após ler os dados do ficheiro para não repetir IDs
        if (maiorId >= PROXIMO_ID.get()) {
            PROXIMO_ID.set(maiorId + 1);
        }
    }

    public int getId() {
        return id;
    }

    public String getDesignacao() {
        return designacao;
    }

    public void setDesignacao(String designacao) {
        this.designacao = designacao;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public GestorColonia getGestorResponsavel() {
        return gestorResponsavel;
    }

    public void setGestorResponsavel(GestorColonia gestorResponsavel) {
        if (this.gestorResponsavel != null) {
            this.gestorResponsavel.removerMissao(this);
        }
        this.gestorResponsavel = gestorResponsavel;
        if (gestorResponsavel != null) {
            gestorResponsavel.adicionarMissao(this);
        }
    }

    public Colonia getColoniaAssociada() {
        return coloniaAssociada;
    }

    public void setColoniaAssociada(Colonia coloniaAssociada) {
        if (this.coloniaAssociada != null) {
            this.coloniaAssociada.removerMissao(this);
        }
        this.coloniaAssociada = coloniaAssociada;
        if (coloniaAssociada != null) {
            coloniaAssociada.adicionarMissao(this);
        }
    }

    public List<Habitante> getEquipa() {
        return equipa;
    }

    public void adicionarMembro(Habitante habitante) {
        if (habitante != null && !equipa.contains(habitante)) {
            equipa.add(habitante);
            habitante.adicionarMissao(this);
        }
    }

    public void removerMembro(Habitante habitante) {
        if (equipa.remove(habitante)) {
            habitante.removerMissao(this);
        }
    }

    public EstadoMissao getEstado() {
        return estado;
    }

    public void setEstado(EstadoMissao estado) {
        this.estado = estado;
    }

    public boolean isConcluida() {
        return this.estado == EstadoMissao.CONCLUIDA;
    }

  @Override
    public String toString() {

       String nomeColonia;
        if (coloniaAssociada != null) {
            nomeColonia = coloniaAssociada.getNome();
        } else {
            nomeColonia = "Sem colónia";
        }

        String nomeGestor;
        if (gestorResponsavel != null) {
            nomeGestor = gestorResponsavel.getNomeCompleto();
        } else {
            nomeGestor = "Sem gestor";
        }

       String infoEquipa;
        if (equipa.isEmpty()) {
            infoEquipa = "Equipa com 0 elementos";
        } else {
            infoEquipa = "Equipa com " + equipa.size() + " membros: " + equipa.get(0).getNomeCompleto();
            for (int i = 1; i < equipa.size(); i++) {
                infoEquipa += "\n\t" + equipa.get(i).getNomeCompleto();
            }
        }
        return "ID: " + id + " | Missão: " + designacao + " | Estado: " + estado + " | Colónia: " + nomeColonia + " | Gestor: " + nomeGestor + " | " + infoEquipa;
    }
}