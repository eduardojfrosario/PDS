import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int tam = 15;
        int count = 0;
        List<String> sopa = new ArrayList<String>();
        List<String> p = new ArrayList<String>();
        List<String> filtredp = new ArrayList<String>();

        try (Scanner in = new Scanner(new FileReader("src/out.txt"))) {
            while (in.hasNextLine()) {
                String line = in.nextLine().trim(); // Remover espaços extras

                if (line.isEmpty()) {
                    System.out.println("O ficheiro não pode conter linhas vazias");
                    return;
                }

                // Remove comentário e mantém apenas a parte relevante
                if (line.contains("#")) {
                    line = line.substring(0, line.indexOf("#")).trim();
                    System.out.println("New line (without comment): " + line);
                }

                // Verifica se tem o tamanho exato de 15 caracteres
                if (count < tam) {
                    if (line.length() != tam) {
                        System.out.println("Erro: Linha " + (count + 1) + " não tem 15 caracteres.");
                        return;
                    }
                    // Verifica se todas as letras são minúsculas
                    if (!line.chars().allMatch(Character::isLowerCase)) {
                        System.out.println("Erro: A linha " + count + " contém caracteres não minúsculos.");
                        return;
                    }
                    // Verifica se é composto por caracteres alfabéticos
                    if (!line.matches("[A-Za-z]+")) {
                        System.out.println("Erro: A palavra " + line + " contém caracteres inválidos.");
                        return;
                    }
                    System.out.println(line);
                    sopa.add(line);
                    count++;
                }
                else {
                    // Verificar se o puzzle tem exatamente 15 linhas
                    if (count != tam) {
                        System.out.println("Erro: O puzzle não tem exatamente 15 linhas.");
                        return;
                    }
                    String[] palavras = line.split("[,;\\s]+");
                    for (String s : palavras) {
                        if (Character.isUpperCase(s.charAt(0)) && s.matches("[A-Za-z]+") && s.length() > 3) {
                            System.out.println("New word: " + s);
                            p.add(s);
                        }
                    }

                }
            }
        }

        System.out.println(sopa);
        System.out.println(p);
        // organizar maior para o mais pequeno
        p.sort((a, b) -> Integer.compare(b.length(), a.length()));
        for (String palavra : p) {
            boolean isSubstring = false;
            for (String maior : filtredp) {
                if (maior.contains(palavra)) {
                    isSubstring = true;
                    break;
                }
            }
            if (!isSubstring) {
                filtredp.add(palavra);
            }
        }

        System.out.println("Lista filtrada de palavras:");
        System.out.println(filtredp);
        // enviar as listas filtredp e sopa para o WSSOLVER
        WSSOLVER.main(sopa, filtredp);
    }
}
