package backend.modelos;

// interface para quem faz login
public interface Autenticavel {
    String getEmail();
    boolean confirmarPass(String pass);
}
