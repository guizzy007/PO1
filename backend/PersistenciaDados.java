package backend;

import java.io.*;

public class PersistenciaDados {
    private static final String FICHEIRO = "dados_sistema.dat";

    public static void guardar(SistemaColonias sistema) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHEIRO))) {
            oos.writeObject(sistema);
            System.out.println("Dados guardados com sucesso em " + FICHEIRO);
        } catch (IOException e) {
            System.out.println("Erro ao guardar dados: " + e.getMessage());
        }
    }

    public static SistemaColonias carregar() {
        File ficheiro = new File(FICHEIRO);
        if (!ficheiro.exists()) {
            return null;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheiro))) {
            SistemaColonias sistema = (SistemaColonias) ois.readObject();
            sistema.reporContadoresIds(); // repõe os IDs para não repetir
            return sistema;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
            return null;
        }
    }
}