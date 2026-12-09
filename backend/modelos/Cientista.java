package backend.modelos;

public class Cientista extends Habitante {
    private String areaCientifica;

    // Construtor q define automaticamente a profissão como "Cientista" ou recebe-a por parâmetro
    public Cientista(String nomeCompleto, String email, Colonia colonia, String areaCientifica, String pass) {
        super(nomeCompleto, email, "Cientista", colonia, pass);
        this.areaCientifica = areaCientifica;
    }

    public String getAreaCientifica() {
        return areaCientifica;
    }

    public void setAreaCientifica(String areaCientifica) {
        this.areaCientifica = areaCientifica;
    }

    @Override
    public String toString() {
        return super.toString() + " | Área Científica: " + areaCientifica;
    }
}