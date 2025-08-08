package Ex02;

import java.io.File;
import java.io.FileNotFoundException;

public class Ex02 {
    public static void main(String[] args) throws FileNotFoundException {
        String fname = "src/Ex02/text.txt";
        Reader normReader = new NormalizationFilter(new TextReader(fname));
        Reader capReader = new CapitalizationFilter(new TextReader(fname));
        Reader vowelReader = new VowelFilter(new TextReader(fname));
        Reader termReader = new TermFilter(new TextReader(fname));

        System.out.println();
        System.out.println("Normalization Filter");
        while (normReader.hasNext()) {
            System.out.println(normReader.next());
        }

        System.out.println();
        System.out.println("Capitalization Filter");
        while (capReader.hasNext()) {
            System.out.println(capReader.next());
        }

        System.out.println();
        System.out.println("Vowel Filter");
        while (vowelReader.hasNext()) {
            System.out.println(vowelReader.next());
        }

        System.out.println();
        System.out.println("Term Filter");
        while (termReader.hasNext()) {
            System.out.println(termReader.next());
        }
    }
}
