//classe abstrata pq todos os novos tps vao ter tipos especificos

import java.util.concurrent.atomic.AtomicInteger; //para gerar os ids  

public abstract class User {
    private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1); //gerar ids auto

    private final int id;
    private String nomeCompleto;
    private String email;

    protected User(String nomeCompleto, String email) {
        this.id = PROXIMO_ID.getAndIncrement();
        this.nomeCompleto = nomeCompleto;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
