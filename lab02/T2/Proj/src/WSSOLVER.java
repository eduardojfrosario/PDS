import java.util.ArrayList;
import java.util.List;

public class WSSOLVER {

    public static void main(List<String> sopa, List<String> filtredp) {
        int linhas = sopa.size(), colunas = sopa.get(0).length();
        List<String> verticais = new ArrayList<String>();
        System.out.println("=========================================================================");
        System.out.println("Inicializar o WSSOLVER");
        System.out.println("=========================================================================");

        
        // Inicializa a lista com strings vazias para cada coluna
        for (int i = 0; i < colunas; i++) {
            verticais.add("");
        }

        for (int i = 0; i < colunas; i++) { // Iterar pelas colunas
            for (int j = 0; j < linhas; j++) { // Iterar pelas linhas
                verticais.set(i, verticais.get(i) + sopa.get(j).charAt(i));
            }
        }
        
        System.out.println("Lista vertical:");
        System.out.println(verticais);
        System.out.println("=========================================================================");

        // Verificar palavras na horizontal e vertical
        verificarPalavras("Horizontal", sopa, filtredp);
        verificarPalavras("Vertical", verticais, filtredp);
        verificarPalavrasDiagonais(sopa, filtredp);
    }

    private static void verificarPalavras(String tipo, List<String> lista, List<String> palavras) {
        for (String palavra : palavras) {
            for (int i = 0; i < lista.size(); i++) {
                // obtem linha/coluna -> depende se a lista é verticais ou sopa
                String linha = lista.get(i);
                // Obtem o index da 1a ocorrencia da palavra
                // Senão encontrado index = -1
                int index = linha.indexOf(palavra.toLowerCase());
    
                // NORMAL
                while (index != -1) {
                    // Horizontal
                    if (tipo.equals("Horizontal")) {
                        System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "Right", 
                            "(" + (i + 1) + ", " + (index + 1) + ")"));
                    } 
                    // Vertical
                    else {
                        System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "Down", 
                            "(" + (index + 1) + ", " + (i + 1) + ")"));
                    }
                    break;
                }
    
                // REVERSED
                // faz o mesmo que o anterior só reverte a palavra
                String reversed = new StringBuilder(linha).reverse().toString();
                int reversedIndex = reversed.indexOf(palavra.toLowerCase());
                while (reversedIndex != -1) {
                    // Horizontal (reversed -> Left)
                    if (tipo.equals("Horizontal")) {
                        System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "Left", 
                            "(" + (i + 1) + ", " + (linha.length() - reversedIndex) + ")"));
                    } 
                    // Vertical (reversed -> Up)
                    else {
                        System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "Up", 
                            "(" + (linha.length() - reversedIndex) + ", " + (i +1) + ")"));
                    }

                    break;
                }
            }
        }
    }

    private static void verificarPalavrasDiagonais(List<String> lista, List<String> palavras) {
        int linhas = lista.size();
        int colunas = lista.get(0).length();

        for (String palavra : palavras) {
            int tam = palavra.length();

            for (int i = 0; i < linhas; i++) {
                for (int j = 0; j < colunas; j++) {
                    // Verificar se a posição (i, j) tem 1a letra da palavra
                    if (lista.get(i).charAt(j) == palavra.toLowerCase().charAt(0)) {
                        
                        // Verifica para Baixo-Direita (BR -> DownRight)
                        if (i + tam <= linhas && j + tam <= colunas) {
                            boolean encontrada = true;
                            for (int k = 1; k < tam; k++) {
                                // A cada iteração, incrementa tanto a linha quanto a coluna (↘)
                                if (lista.get(i + k).charAt(j + k) != palavra.toLowerCase().charAt(k)) {
                                    encontrada = false;
                                    break;
                                }
                            }
                            if (encontrada) {
                                System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "DownRight", 
                                    "(" + (i + 1) + ", " + (j + 1) + ")"));
                            }
                        }

                        // Verifica para Baixo-Esquerda (BL - DownLeft)
                        if (i + tam <= linhas && j - tam + 1 >= 0) {
                            boolean encontrada = true;
                            for (int k = 1; k < tam; k++) {
                                // A cada iteração, incrementa a linha e decrementa a coluna (↙)
                                if (lista.get(i + k).charAt(j - k) != palavra.toLowerCase().charAt(k)) {
                                    encontrada = false;
                                    break;
                                }
                            }
                            if (encontrada) {
                                System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "DownLeft", 
                                    "(" + (i + 1) + ", " + (j + 1) + ")"));
                            }
                        }

                        // Verifica para Cima-Direita (UR - UpRight)
                        if (i - tam + 1 >= 0 && j + tam <= colunas) {
                            boolean encontrada = true;
                            for (int k = 1; k < tam; k++) {
                                // A cada iteração, decrementa a linha e incrementa a coluna (↗)
                                if (lista.get(i - k).charAt(j + k) != palavra.toLowerCase().charAt(k)) {
                                    encontrada = false;
                                    break;
                                }
                            }
                            if (encontrada) {
                                System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "UpRight", 
                                    "(" + (i + 1) + ", " + (j + 1) + ")"));
                            }
                        }

                        // Verifica para Cima-Esquerda (UL - UpLeft)
                        if (i - tam + 1 >= 0 && j - tam + 1 >= 0) {
                            boolean encontrada = true;
                            for (int k = 1; k < tam; k++) {
                                // A cada iteração, decrementa tanto a linha quanto a coluna (↖)
                                if (lista.get(i - k).charAt(j - k) != palavra.toLowerCase().charAt(k)) {
                                    encontrada = false;
                                    break;
                                }
                            }
                            if (encontrada) {
                                System.out.println(String.format("%-17s %-4s %-7s %s", palavra, palavra.length(), "UpLeft", 
                                    "(" + (i + 1) + ", " + (j + 1) + ")"));
                            }
                        }
                    }
                }
            }
        }
    }
}
