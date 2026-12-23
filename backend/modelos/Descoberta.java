package backend.modelos;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Descoberta implements Serializable, Ids {
    private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1);
    private final int id;
    private Missao missaoAssociada;
    private Habitante habitanteResponsavel;
    private String tipoDescoberta;
    private LocalDate dataDescoberta;
    private String descricao;
    


public Descoberta(Missao missaoAssociada, Habitante habitanteResponsavel, String tipoDescoberta, LocalDate dataDescoberta, String descricao){
    if(missaoAssociada==null || habitanteResponsavel==null){
        throw new IllegalArgumentException("Missao e habitante responsavel sao obrigatorios.");

    }
    if (!missaoAssociada.getEquipa().contains(habitanteResponsavel)){
        throw new IllegalArgumentException ("O habitante nao pertence a equipa desta missao");

    }
    this.id = PROXIMO_ID.getAndIncrement();
        this.missaoAssociada = missaoAssociada;
        this.habitanteResponsavel = habitanteResponsavel;
        this.tipoDescoberta = tipoDescoberta;
        this.dataDescoberta = dataDescoberta;
        this.descricao = descricao;

        habitanteResponsavel.adicionarDescoberta(this);
}

public static void atualizarProximoId(int maiorId) { // repõe o contador após ler os dados do ficheiro para não repetir IDs
        if (maiorId >= PROXIMO_ID.get()) {
            PROXIMO_ID.set(maiorId + 1);
        }
    }

    public int getId() {
        return id;
    }
    public Missao getMissaoAssociada() {
        return missaoAssociada;
    }

    public Habitante getHabitanteResponsavel() {
        return habitanteResponsavel;
    }

    public String getTipoDescoberta() {
        return tipoDescoberta;
    }

    public void setTipoDescoberta(String tipoDescoberta) {
        this.tipoDescoberta = tipoDescoberta;
    }

    public LocalDate getDataDescoberta() {
        return dataDescoberta;
    }

    public void setDataDescoberta(LocalDate dataDescoberta) {
        this.dataDescoberta = dataDescoberta;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        String nomeMissao = (missaoAssociada != null) ? missaoAssociada.getDesignacao() : "Sem missão";
        String nomeResp = (habitanteResponsavel != null) ? habitanteResponsavel.getNomeCompleto() : "Desconhecido";
        return "ID: " + id + " | Tipo: " + tipoDescoberta + " | Data: " + dataDescoberta + " | Missão: " + nomeMissao + " | Responsável: " + nomeResp + " | Descrição: " + descricao;
    }
}