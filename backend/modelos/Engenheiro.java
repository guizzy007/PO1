package backend.modelos;    

public class Engenheiro extends Habitante{
    private String especialidade;

    public Engenheiro(String nomeCompleto, String email, String profissao, Colonia colonia, String especialidade, String pass) {
        super(nomeCompleto, email, profissao, colonia, pass);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {              //para mostrar os dados do engenheiro
        return super.toString() + " | Especialidade: " + especialidade;
    }
}