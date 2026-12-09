package backend;
import backend.modelos.*; //o import 

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class SistemaColonias implements Serializable {
    private List<User> users;
    private List<Colonia> colonias;
    private List<Missao> missoes;
    private List<Descoberta> descobertas;

    public SistemaColonias() {
        this.users = new ArrayList<>();
        this.colonias = new ArrayList<>();
        this.missoes = new ArrayList<>();
        this.descobertas = new ArrayList<>();
        inicializarAdmin();
    }

    private void inicializarAdmin() {
        // Adiciona um administrador padrão ao sistema
        Admin admin = new Admin("adm", "adm@teste.com", "6767");
        users.add(admin);
    }

    public List<User> getUsers() {
        return users;
    }
}

