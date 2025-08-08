package Ex02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextReader implements Reader{
    File file;
    Scanner fileReader;

    public TextReader(String fname) throws FileNotFoundException {
        this.file = new File(fname);
        this.fileReader = new Scanner(file);
    }

    @Override
    public boolean hasNext() {
        return fileReader.hasNextLine();
    }

    @Override
    public String next() {
        if (hasNext()) {
            return fileReader.nextLine();
        }
        System.out.println("Reached the end of the file");
        return null;
    }
}
