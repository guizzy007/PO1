package backend;

public class GestorColonia extends user {
    private String coloniaGerida;
    private int missoesVisionadas;

    public GestorColonia(String nomeCompleto, String email, String profissao, String colonia, String coloniaGerida, String pass) {
        super(nomeCompleto, email, profissao, colonia, pass);
        this.coloniaGerida = coloniaGerida;
        this.missoesVisionadas = 0;
    }

    public String getColoniaGerida() {
        return coloniaGerida;
    }

    public void setColoniaGerida(String coloniaGerida) {
        this.coloniaGerida = coloniaGerida;
    }

    public int getMissoesVisionadas() {
        return missoesVisionadas;
    }

    public void setMissoesVisionadas(int missoesVisionadas) {
        this.missoesVisionadas = missoesVisionadas;
    }

    @Override
    public String toString() {              //para mostrar os dados do gestor
        return super.toString() + " | Colónia Gerida: " + coloniaGerida + " | Missões Visionadas: " + missoesVisionadas;
    }
}