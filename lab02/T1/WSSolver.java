/*
O programa deve verificar se:
1. O puzzle é sempre quadrado, com o tamanho exato de 15x15. -> DONE

2. As letras do puzzle estão em minúsculas. -> DONE

3. Na lista, as palavras têm a primeira letra em maiúsculas. -> DONE

4. O caracter '#' sinaliza um comentário. -> DONE

5. As palavras são compostas por caracteres alfabéticos. -> DONE

6. No puzzle e na lista de palavras, o ficheiro não pode conter linhas vazias. -> DONE

7. Cada linha pode ter mais do que uma palavra, separadas por vírgula, espaço ou ponto e vírgula. -> DONE

8. As palavras têm de ter pelo menos 3 caracteres. -> DONE

9. Todas as palavras da lista têm de estar no puzzle e apenas uma vez.

10. A lista de palavras pode conter palavras com partes iguais (por exemplo, pode conter "FARO" e "FAROL"). 
    Nestes casos, deve ser considerada apenas a maior ("FAROL"). -> DONE
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WSSolver {

    public static String[] cleanText(String puzzle) {
        List<String> cleanedText = new ArrayList<>(); 

        for (String linha : puzzle.split("\n")) { 
            if (linha.contains("#")) { // eliminar comentarios
                linha = linha.substring(0, linha.indexOf("#"));
            }
            linha = linha.trim();
            if (linha.isEmpty()) {
                cleanedText.add("-1"); 
   
            } else {
                cleanedText.add(linha); 
            }
        }
        return cleanedText.toArray(new String[0]);
    }

    public static String[] findWords(String[] cleanedText) {
        List<String> wordsList = new ArrayList<>(); 

        for (String linha : cleanedText) { 
            if (linha.contains(";") || linha.contains(",") || linha.contains(" ")) {
                String[] words = linha.split("[,; ]+"); // Separa as palavras por vírgula, ponto e vírgula ou espaço
                for (String word : words) {
                    if (!word.isEmpty() && Character.isUpperCase(word.charAt(0)) && word.matches("[a-zA-Z]+") && word.length() >= 3) { // adiciona apenas palavras a iniciar por uma letra maiúscula
                        wordsList.add(word);
                    } else {
                        wordsList.add("-1"); // sinalizar que achou uma palavra inválida
                    }
                }
            }   
        }

        // palavras semelhantes e optar pela maior
        for (int i = 0; i < wordsList.size(); i++) {
            for (int j = i + 1; j < wordsList.size(); j++) {
                if (wordsList.get(j).startsWith(wordsList.get(i))) {
                    wordsList.remove(i);
                    i--;
                    break;
                } else if (wordsList.get(i).startsWith(wordsList.get(j))) {
                    wordsList.remove(j);
                    j--;
                }
            }
        }

        return wordsList.toArray(new String[0]); 
    }

    // retornar o puzzle
    public static String[] findPuzzle(String[] cleanedText) {
        List<String> puzzleList = new ArrayList<>();
        int cnt = 0;
        
        for (String linha : cleanedText) { 
            if (linha.matches("^[a-z]{15}$")) {  // Apenas minúsculas e exatamente 15 caracteres
                puzzleList.add(linha);
                cnt++;
            }
        }
    
        if (cnt != 15) {
            puzzleList.add("-1"); // O puzzle deve ter exatamente 15 linhas
        }
    
        return puzzleList.toArray(new String[0]);
    }
    

    public static boolean isValidPuzzle(String[] puzzle, String[] words) {

        for (String linha : puzzle) {
            if (linha.equals("-1")) {
                return false;
            }
        }
        for (String word : words) {
            if (word.equals("-1")) {
                return false;
            }
        }
        return true;
    }

    // coordenadas da primeira letra da palavra
    public static List<String[]> getDirection(String word, String[] puzzle) {
        char prim = Character.toLowerCase(word.charAt(0));
        int len = word.length();
        List<String[]> directions = new ArrayList<>();

        // Verificar todas as direções possíveis (direita, esquerda, baixo, cima, diagonal)
        for (int linha = 0; linha < puzzle.length; linha++) {
            for (int coluna = 0; coluna < puzzle[linha].length(); coluna++) {

                if (puzzle[linha].charAt(coluna) == prim) {

                    if (coluna + len <= puzzle[linha].length()) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha].charAt(coluna + i) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"Right", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }

                    if (coluna - len >= -1) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha].charAt(coluna - i) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"Left", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }

                    if (linha + len <= puzzle.length) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha + i].charAt(coluna) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"Down", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }

                    if (linha - len >= -1) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha - i].charAt(coluna) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"Up", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }

                    if (linha + len <= puzzle.length && coluna - len >= -1) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha + i].charAt(coluna - i) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"DownLeft", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }

                    if (linha + len <= puzzle.length && coluna + len <= puzzle[linha].length()) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha + i].charAt(coluna + i) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"DownRight", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }

                    if (linha - len >= -1 && coluna - len >= -1) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha - i].charAt(coluna - i) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"UpLeft", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }   
                    }

                    if (linha - len >= -1 && coluna + len <= puzzle[linha].length()) {
                        boolean match = true;
                        for (int i = 1; i < len; i++) {
                            if (puzzle[linha - i].charAt(coluna + i) != word.charAt(i)) {
                                match = false;
                                break;
                            }
                        }
                        if (match) {
                            directions.add(new String[]{"UpRight", String.valueOf(linha + 1), String.valueOf(coluna + 1)});
                        }
                    }
                }
            }
        }

        return directions;
    }

    // esquema
    public static void printPuzzle(String[] puzzle, List<String[]> directions, BufferedWriter writer) throws IOException {
        char[][] esquema = new char[15][15]; 

        for (int i = 0; i < puzzle.length; i++) {
            for (int j = 0; j < puzzle[i].length(); j++) {
                esquema[i][j] = '_';
            }
        }

        for (String[] direction : directions) {
            String pos = direction[0];
            int x = Integer.parseInt(direction[1]) - 1;
            int y = Integer.parseInt(direction[2]) - 1;
            int len = direction[3].length();

            for (int i = 0; i < len; i++) {
                if (pos.equals("Up") && x - i >= 0) {
                    esquema[x - i][y] = Character.toUpperCase(puzzle[x - i].charAt(y));
                } else if (pos.equals("Down") && x + i < 15) {
                    esquema[x + i][y] = Character.toUpperCase(puzzle[x + i].charAt(y));
                } else if (pos.equals("Left") && y - i >= 0) {
                    esquema[x][y - i] = Character.toUpperCase(puzzle[x].charAt(y - i));
                } else if (pos.equals("Right") && y + i < 15) {
                    esquema[x][y + i] = Character.toUpperCase(puzzle[x].charAt(y + i));
                } else if (pos.equals("UpLeft") && x - i >= 0 && y - i >= 0) {
                    esquema[x - i][y - i] = Character.toUpperCase(puzzle[x - i].charAt(y - i));
                } else if (pos.equals("UpRight") && x - i >= 0 && y + i < 15) {
                    esquema[x - i][y + i] = Character.toUpperCase(puzzle[x - i].charAt(y + i));
                } else if (pos.equals("DownLeft") && x + i < 15 && y - i >= 0) {
                    esquema[x + i][y - i] = Character.toUpperCase(puzzle[x + i].charAt(y - i));
                } else if (pos.equals("DownRight") && x + i < 15 && y + i < 15) {
                    esquema[x + i][y + i] = Character.toUpperCase(puzzle[x + i].charAt(y + i));
                }
            }
        }

        for (int i = 0; i < esquema.length; i++) {
            for (int j = 0; j < esquema[i].length; j++) {
                System.out.print(esquema[i][j] + " ");
                writer.write(esquema[i][j] + " ");
            }
            System.out.println();
            writer.newLine();
        }
    }

    public static void printDirections(List<String[]> directions, String[] words, BufferedWriter writer) throws IOException {
        int index = 0;
        for (String[] direction : directions) {
            
            String formattedDirection = String.format("%-15s %6s %5s,%1s %10s", direction[3], words[index].length(), direction[1], direction[2], direction[0]);
            System.out.println(formattedDirection);
            writer.write(formattedDirection);
            writer.newLine();
            index++;
        }
    }

    public static void main(String[] args) {
        try {
            String pasta_path = "soup_files/";
            String result_pasta_path = "result_files/";

            File dir = new File(pasta_path);
            String[] files = dir.list();

            int output_num = 1;
            for (String file_name : files) {
                System.out.println("\nFicheiro: " + file_name);

                File file = new File(pasta_path + file_name);
                Scanner scanner = new Scanner(file);
                StringBuilder texto = new StringBuilder(); 

                while (scanner.hasNextLine()) {
                    texto.append(scanner.nextLine()).append("\n");
                }
                scanner.close();
                
                // limpar texto          
                String[] cleanedText = cleanText(texto.toString());
                String[] puzzle = findPuzzle(cleanedText);
                String[] words = findWords(cleanedText);

                if (isValidPuzzle(puzzle, words)) {
                    System.out.println("\nO ficheiro é válido.");
                } else {
                    System.out.println("\nO ficheiro não é válido.");
                }

                System.out.println("\nPuzzle:");
                for (String linha : puzzle) {
                    if (linha.equals("-1")) {
                        continue;
                    }
                    System.out.println(linha);
                }

                System.out.println("\nPalavras encontradas:");
                for (String word : words) {
                    if (word.equals("-1")) {
                        continue;
                    }
                    System.out.println(word.toUpperCase());
                }
                
                // output para ficheiro
                List<String[]> allDirections = new ArrayList<>();
                for (String word : words) {
                    if (word.equals("-1")) {
                        continue;
                    }
                    List<String[]> resultado = getDirection(word, puzzle);
                    for (String[] direction : resultado) {
                        direction = new String[]{direction[0], direction[1], direction[2], word};
                        allDirections.add(direction);
                    }
                }
                System.out.println("\n");

                try (BufferedWriter writer = new BufferedWriter(new FileWriter(String.format(result_pasta_path + "sopa0%d_result.txt", output_num)))) {
                    output_num++;
                    printDirections(allDirections, words, writer);
                    writer.newLine();
                    printPuzzle(puzzle, allDirections, writer);
                } catch (IOException e) {
                    System.out.println("\nErro ao escrever no ficheiro.");
                }
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("\nO ficheiro não foi encontrado.");
        }
    }
}




