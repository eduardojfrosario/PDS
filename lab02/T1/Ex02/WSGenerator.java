package Ex02;
import java.util.List;

public class WSGenerator {
    public static void main(String[] args) {
        // Atributos
        String wordlistFile;
        String outputFile;
        List<String> words;
        SopaDeLetras sopa;
        FileUtilities fileUtilities;
        int flag = 0;
        if (args.length < 4 || !args[0].equals("-w") || !args[2].equals("-s")) {
            System.out.println("Usage: java WSGenerator -w <wordlist.txt> -s <output.txt>");
            return;
        }
        wordlistFile  = args[1];
        outputFile    = args[3];
        fileUtilities = new FileUtilities();

        words = fileUtilities.readWordList(wordlistFile);
        sopa  = new SopaDeLetras(15);
        sopa.generateSopaDeLetras(words);
        sopa.printGrid();
        sopa.printWords();
        flag = sopa.saveToFile(outputFile);
        if (flag == 1){System.out.println("Ficheiro criado com sucesso! =)");
        } else {System.out.println("Não conseguiu criar o ficheiro! =(");}
        return;
    }
}
