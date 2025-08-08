import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class WSGenerator {
    public static void main(String[] args) throws Exception {
        File file_in = null;
        File file_out = null;
        boolean saveToFile = false;
        // Validação dos args
        // verificar args
        if (args.length == 4) {
            if (args[0].equals("-w") && args[2].equals("-s")){
                file_in = new File(args[1]);
                file_out = new File(args[3]);
                saveToFile = true;
            } else if (args[0].equals("-s") && args[2].equals("-w")) {
                file_in = new File(args[3]);
                file_out = new File(args[1]);
                saveToFile = true;
            } else {
                System.out.println("Usage: java WSGenerator -w <wordlist> -s <output>");
                System.exit(1);
            }
        } else if (args.length == 2) {
            if (args[0].equals("-w")) {
                file_in = new File(args[1]);
            } else {
                System.out.println("Usage: java WSGenerator -w <wordlist>");
                System.exit(1);
            }
        } else {
            System.err.println("Usage: java WSGenerator -w <wordlist> -s <output>");
            System.exit(1);
        }

        // array para armazenar palavras chaves
        ArrayList<String> word_lst = new ArrayList<>();

        // Leitura do file_in
        try(BufferedReader bf = new BufferedReader(new FileReader(file_in))) {
            String line;
            while ((line = bf.readLine()) != null) {
                String[] new_line = line.split("[,;\\s]+");
                for (String word : new_line) {
                    word_lst.add(word.trim());
                    //System.out.println(word.trim());
                }
            }
        }
        // ordenar arraylist do maior para o mais pequeno
        // para não causar o problema de não ter espaço para uma palavra grande
        word_lst.sort((a, b) -> Integer.compare(b.length(), a.length()));

        int tam = 15;
        char[][] result = new char[tam][tam];
        // array bidirecional de espaços em branco
        for(int i = 0; i < tam; i++) {
            for(int j = 0; j < tam; j++) {
                //char c = (char) (Math.random() * 26 + 'a');
                result[i][j] = ' ';
                //System.out.print(c);
                //System.out.print(result[i][j]);
            }
            //sSystem.out.println("\t");
        }

        // Direções possiveis (dx, dy)
        int[][] directions = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0}, // R, D, L, U
            {1, 1}, {-1, -1}, {1, -1}, {-1, 1} // Diagonais
        };
        
        // para cada palavra...
        for(String palavra : word_lst) {
            boolean placed = false;
            int tentativas = directions.length;

            while (!placed && tentativas > 0) {
                tentativas--;

                // escolher random ponto no array bidirecional
                int x = (int) (Math.random() * tam);
                int y = (int) (Math.random() * tam);
                // escolher direção possivel random
                int[] d = directions[(int) (Math.random() * directions.length)];
                // separar os valores de 'd'
                int dx = d[0], dy = d[1];

                // verificar se é possivel posicionar
                // se sim, posicionar
                if (canPlaceWord(result, palavra, x, y, dx, dy)) {
                    PlaceWord(result, palavra, x, y, dx, dy);
                    placed = true;
                }
            }
        }

        // preencher com random letras o resto
        for(int i = 0; i < tam; i++) {
            for(int j = 0; j < tam; j++) {
                if(result[i][j] == ' ') {
                    char c = (char) (Math.random() * 26 + 'a');
                    result[i][j] = c;
                }
            }
        }


        // escrever result no file_out
        if (saveToFile) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_out))) {
                // sopa de letras
                for (int i = 0; i < tam; i++) {
                    for (int j = 0; j < tam; j++) {
                        writer.write(result[i][j]);
                    }
                    writer.newLine(); // new line
                }
                // palavras 'chaves'
                for (String palavra : word_lst) {
                    writer.write(palavra);
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Erro ao escrever no ficheiro: " + e.getMessage());
            }
        } else {
            // Se não há ficheiro de saída, imprime no terminal
            for (int i = 0; i < tam; i++) {
                for (int j = 0; j < tam; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("\nPalavras-chave:");
            for (String palavra : word_lst) {
                System.out.println(palavra);
            }
        }
    }

    private static boolean canPlaceWord(char[][] result, String palavra, int x, int y, int dx, int dy) {
        int tam = result.length;
        // vai ver para cada ponto
        for(int i = 0; i < palavra.length(); i++) {
            // novas posiçoes (posiçao da proxima letra, conforme a direção)
            int nx = x + i * dx;
            int ny = y + i * dy;

            // se NÃO pertencer ao array
            if (nx < 0 || ny < 0 || nx >= tam || ny >= tam) {
                return false;
            }
            // se tiver letra -> ou seja não tem espaço
            //  e se ela NÃO for igual a letra da palavra
            if (result[nx][ny] != ' ' && result[nx][ny] != palavra.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private static void PlaceWord(char[][] result, String palavra, int x, int y, int dx, int dy){
        palavra = palavra.toLowerCase();
        for(int i = 0; i < palavra.length(); i++) {
            // na proxima posição colocar a letra da palavra
            int nx = x + i * dx;
            int ny = y + i * dy;
            result[nx][ny] = palavra.charAt(i);
        }
    }
}
