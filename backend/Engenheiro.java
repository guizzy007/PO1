package backend;

public class Engenheiro extends Habitante{
    private String especialidade;

    public Engenheiro(String nomeCompleto, String email, String profissao, String colonia, String especialidade) {
        super(nomeCompleto, email, profissao, colonia);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}