package backend.modelos;

// Enum restringe o estado apenas às 3 opções válidas do enunciado (já é Serializable por defeito)
public enum EstadoMissao {
    PLANEADA("Planeada"),
    EM_CURSO("Em curso"),
    CONCLUIDA("Concluída");

    private final String descricao;

    EstadoMissao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}