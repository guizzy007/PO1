package backend.modelos;

public abstract class Habitante extends User {
    private String profissao;
    private Colonia colonia;

    protected Habitante(String nomeCompleto, String email, String profissao, Colonia colonia, String pass) {
        super(nomeCompleto, email, pass);
        this.profissao = profissao;
        this.colonia = colonia;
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

    @Override
    public String toString() {
    String nomeColonia = (colonia != null) ? colonia.getNome() : "Sem colónia";
        return super.toString() + " | Profissão: " + profissao + " | Colónia: " + nomeColonia;
    }
}
