//classe abstrata pq todos os novos tps vao ter tipos especificos
package backend.modelos;
import java.util.concurrent.atomic.AtomicInteger; //para gerar ids  
import java.io.Serializable; // para gravar em ficheiros binários

public abstract class User implements Serializable, Ids, Autenticavel { //implementa Ids e Autenticavel
    private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1); //gerar ids auto

    private final int id;
    private String nomeCompleto;
    private String email;
    private String pass;

    protected User(String nomeCompleto, String email, String pass) { //construtor protegido para ser chamado pelas subclasses
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("O nome completo não pode ser vazio.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O email não pode ser vazio.");
        }
        if (pass == null || pass.isBlank()) {
            throw new IllegalArgumentException("A palavra-passe não pode ser vazia.");
        }
        this.id = PROXIMO_ID.getAndIncrement();
        this.nomeCompleto = nomeCompleto;
        this.email = email;
        this.pass = pass;
    }

    
    public static void atualizarProximoId(int maiorId) { // repõe o contador após ler os dados do ficheiro para não repetir IDs
        if (maiorId >= PROXIMO_ID.get()) {
            PROXIMO_ID.set(maiorId + 1);
        }
    }

    public boolean confirmarPass(String pass) { //confirma se a senha dada é igual a senha guardada
        return pass != null && pass.equals(this.pass);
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

    public void setPass(String pass) {
        this.pass = pass;
    }

    @Override
    public String toString() {                  //para mostrar os dados do user 
        return "ID: " + id + " | Nome: " + nomeCompleto + " | Email: " + email;
    }
}
