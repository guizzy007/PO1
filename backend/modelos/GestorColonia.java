package backend.modelos;

import java.util.ArrayList;
import java.util.List;

public class GestorColonia extends User implements ComEstatisticas {
    private Colonia coloniaGerida;
    private List<Missao> missoesSupervisionadas;

    public GestorColonia(String nomeCompleto, String email, String pass, Colonia coloniaGerida) {
        super(nomeCompleto, email, pass);
        this.coloniaGerida = coloniaGerida;
        this.missoesSupervisionadas = new ArrayList<>();
    }

    public Colonia getColoniaGerida() {
        return coloniaGerida;
    }

    public void setColoniaGerida(Colonia coloniaGerida) {
        this.coloniaGerida = coloniaGerida;
    }

    // n de missoes supervisionadas
    public int getNumeroMissoesSupervisionadas() {
        return missoesSupervisionadas.size();
    }

    public List<Missao> getMissoesSupervisionadas() {
        return missoesSupervisionadas;
    }

    public void adicionarMissao(Missao missao) {
        if (missao != null && !missoesSupervisionadas.contains(missao)) {
            missoesSupervisionadas.add(missao);
        }
    }

    public void removerMissao(Missao missao) {
        missoesSupervisionadas.remove(missao);
    }

    @Override
    public String obterResumoEstatisticas() {
        return "Missões supervisionadas: " + getNumeroMissoesSupervisionadas();
    }

    @Override
    public String toString() {
        String nomeColonia = (coloniaGerida != null) ? coloniaGerida.getNome() : "Sem colónia atribuída";
        return super.toString() + " | Colónia Gerida: " + nomeColonia + " | Missões Supervisionadas: " + getNumeroMissoesSupervisionadas();
    }
}