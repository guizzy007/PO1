package frontend;

import java.util.Scanner;

/**
 * Utilitário para entrada e saída de dados em modo de texto.
 * Garante leitura robusta sem falhas por entradas inválidas.
 */
public class Consola {
    private static final Scanner SCANNER = new Scanner(System.in);

    private Consola() {
    }

    public static void titulo(String texto) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("  " + texto);
        System.out.println("========================================");
    }

    public static String lerTexto(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            throw new IllegalStateException("Entrada terminada.");
        }
        return SCANNER.nextLine().trim();
    }

    public static String lerTextoObrigatorio(String prompt) {
        while (true) {
            String valor = lerTexto(prompt);
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Erro: este campo não pode estar vazio.");
        }
    }

    public static String lerEmail(String prompt) {
        while (true) {
            String email = lerTextoObrigatorio(prompt);
            if (email.contains("@") && email.contains(".") && !email.contains(" ")) {
                return email;
            }
            System.out.println("Erro: introduza um email válido (ex: nome@colonia.pt).");
        }
    }

    public static int lerInteiro(String prompt) {
        while (true) {
            String entrada = lerTexto(prompt);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Erro: introduza um número inteiro válido.");
            }
        }
    }

    public static int lerOpcao(String prompt, int min, int max) {
        while (true) {
            int opcao = lerInteiro(prompt);
            if (opcao >= min && opcao <= max) {
                return opcao;
            }
            System.out.println("Erro: escolha uma opção entre " + min + " e " + max + ".");
        }
    }

    public static boolean confirmar(String prompt) {
        while (true) {
            String resposta = lerTexto(prompt + " (s/n): ").toLowerCase();
            if (resposta.equals("s") || resposta.equals("sim")) {
                return true;
            }
            if (resposta.equals("n") || resposta.equals("nao") || resposta.equals("não")) {
                return false;
            }
            System.out.println("Erro: responda com 's' ou 'n'.");
        }
    }

    public static void pausar() {
        System.out.print("\nPrima Enter para continuar...");
        if (SCANNER.hasNextLine()) {
            SCANNER.nextLine();
        }
    }
}
