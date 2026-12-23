package backend.modelos;
import java.util.ArrayList;
import java.util.List;

public abstract class Habitante extends User implements ComEstatisticas {
    private String profissao;
    private Colonia colonia;
    private List<Missao> missoes;
    private List<Descoberta> descobertas;

    protected Habitante(String nomeCompleto, String email, String profissao, Colonia colonia, String pass) {
        super(nomeCompleto, email, pass);
        this.profissao = profissao;
        this.colonia = colonia;
        this.missoes = new ArrayList<>();
        this.descobertas = new ArrayList<>();
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public Colonia getColonia() {
        return colonia;
    }

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }

    public List<Descoberta> getDescobertas() {
        return descobertas;
    }

    public void adicionarDescoberta(Descoberta descoberta) {
        if (descoberta != null && !descobertas.contains(descoberta)) {
            descobertas.add(descoberta);
        }
    }

    public int getNumeroDescobertasRegistadas() {
        return descobertas.size();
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

    public int getNumeroMissoesRealizadas() {
        int total = 0;
        for (Missao m : missoes) {
            if (m.isConcluida()) {
                total++;
            }
        }
        return total;
    }

    @Override
    public String obterResumoEstatisticas() {
        return "Missões realizadas: " + getNumeroMissoesRealizadas()
                + " | Descobertas registadas: " + getNumeroDescobertasRegistadas();
    }

    @Override
    public String toString() {
        String nomeColonia = (colonia != null) ? colonia.getNome() : "Sem colónia";
        return super.toString() + " | Profissão: " + profissao + " | Colónia: " + nomeColonia
                + " | Missões realizadas: " + getNumeroMissoesRealizadas()
                + " | Descobertas: " + getNumeroDescobertasRegistadas();
    }
}