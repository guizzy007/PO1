package backend;

public abstract class Habitante extends User {
    private String profissao;
    private String colonia;

    protected Habitante(String nomeCompleto, String email, String profissao, String colonia, String pass) {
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

    public String getColonia() {
        return colonia;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    @Override
    public String toString() {      //para mostrar os dados do habitante
        return super.toString() + " | Profissão: " + profissao + " | Colónia: " + colonia;
    }
}
