import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.SplittableRandom;

public class SoupFile {
    public static void readPuzzleFile(File file, Soup soup) throws IOException {
        Scanner scanner = new Scanner(file);
        int leterCount = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.contains("#")) {
                line = line.split("#")[0].trim();
            }

            if (line.isEmpty()) {
                throw new IOException("Erro: Empty Line");
            }

            if (leterCount < soup.getPuzzleSize()) {
                if (line.length() != soup.getPuzzleSize() || !line.matches("[a-z]+")) {
                    throw new IOException("Erro: Puzzle lines need to be 15 characters long and lowercase.");
                }
                soup.getPuzzle().add(line);

            } else {
                String[] palavras = line.split("[ ;,]");

                for (String word : palavras) {
                    if (!word.matches("[A-Z][a-z]") && !Character.isUpperCase(word.charAt(0)) && word.length() < 3) {
                        throw new IOException("Erro: Words need to start with uppercase, composed of alphabetic characters and at least 3 characteres");
                    }
                    soup.getWords().add(word);
                }

            }
            leterCount++;
        }
        scanner.close();

        ArrayList<String> words = soup.getWords();
        for (int i = 0; i < words.size(); i++) {
            for (int j = 0; j < words.size(); j++) {
                String word = words.get(i);
                String nextWord = words.get(j);
                String wordLower = word.toLowerCase();
                String newWordLower = nextWord.toLowerCase();

                if (wordLower.contains(newWordLower) && nextWord.length() < word.length()) {
                    soup.getWords().remove(nextWord);
                }
            }
        }
    }

    public static void writeSolutionToFile(File file, Soup soup) throws IOException {

        String fileName = file.getAbsolutePath();
        String[] fileNameParts = fileName.split("\\.");
        String fileSolution = fileNameParts[0] + "_result." + fileNameParts[1];


        FileWriter writer = new FileWriter(fileSolution);

        String format = "%-12s %3d %8s %s\n";  // espaco entre as col
        for (Word solucao : soup.getSolutions()) {
            String coordinates = solucao.getY() + 1 + "," + (solucao.getX() + 1);  // coordenadas com virgula e +1 para comecar no 1 como o stor quer no guiao

            String output = String.format(format,
                    solucao.getName(),
                    solucao.getLength(),
                    coordinates,
                    solucao.getDirection().getName());

            writer.write(output);
        }


        //primeiro matriz 15x15 só de tracinhos
        ArrayList<String> grelha = new ArrayList<>();
        String traco = "-".repeat(15);

        for (int i = 0; i < soup.getPuzzleSize(); i++) {
            grelha.add(traco);
        }

        writer.write("\n"); //separar as cenas

        // dois for: um para ver as palavras e outro para ir adicionando na grelha
        for (Word palavra : soup.getSolutions()) {
            String nome = palavra.getName().toUpperCase();
            int len = palavra.getLength();
            int x = palavra.getX();
            int y = palavra.getY();
            int[] dir = palavra.getDirection().getDirection(); // primeiro é ir buscar direction da class Direction e depois direction da class Word

            // ver a posicao na sopa
            for (int letter = 0; letter < len; letter++) {
                int col = x + letter * dir[1];
                int linha = y + letter * dir[0];

                // a string nao da para mudificar no w3 diz que se usa char[]
                char[] rowArray = grelha.get(linha).toCharArray();

                // Modify the character at the given position
                rowArray[col] = nome.charAt(letter);
                String newRow = new String(rowArray);
                grelha.set(linha, newRow);

            }
        }

        for (int line = 0; line < soup.getPuzzleSize(); line++) {
            if (grelha.get(line).equals(traco)) {
                continue;
            }
            writer.write(grelha.get(line) + "\n");
        }

        writer.close();
    }

    public static void writePuzzleFile(HashMap<String, String> fileNames, Soup soup) throws IOException {
        // na sopa vou buscar o puzzle e as solucoes


        File fileToWrite = new File(fileNames.get("s"));
        try (FileWriter writer = new FileWriter(fileToWrite)) {

            for (String line : soup.getPuzzle()) {
                writer.write(line + "\n");
            }

            for (String word : soup.getWords()) {
                writer.write(word + "\n");
            }
        } catch (Exception e) {
            throw new IOException("Error Writing to file");
        }
    }

    public static void readWordsFile(HashMap<String, String> fileNames, Soup soup) throws IOException {
        File fileToRead = new File(fileNames.get("w"));
        ArrayList<String> saveWords = new ArrayList<>();

        Scanner scanner = new Scanner(fileToRead);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                saveWords.add(line);
            }
        }
        soup.setWords(saveWords);
    }
}
