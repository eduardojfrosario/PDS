import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class WSGenerator {
    public static void main(String[] args) throws IOException {
        assert(args.length == 2 || args.length == 4);
        HashMap<String, String> fileNames = new HashMap<>();

        ArrayList<String> puzzle = new ArrayList<>();
        ArrayList<Word> solutions = new ArrayList<>();
        ArrayList<String> words = new ArrayList<>();
        int puzzleSize = 15;

        Soup soup = new Soup(puzzle, puzzleSize, solutions, words);

        // checking the arguments
        for (int i = 0; i < args.length; i+=2) {
            switch (args[i]) {
                case "-w":
                    fileNames.put("w", args[i + 1]);
                    break;

                case "-s":
                    fileNames.put("s",args[i + 1]);
                    break;
                default:
                    throw new RuntimeException("Invalid Arguments");
            }
        }

        SoupFile.readWordsFile(fileNames, soup);

        SoupGenerator generator = new SoupGenerator(soup);
        generator.generatePuzzle();

        if (fileNames.size() == 2) {
            SoupFile.writePuzzleFile(fileNames, soup);
        } else {
            for (String line : soup.getPuzzle()) {
                System.out.println(line);
            }
            for (String word : soup.getWords()) {
                System.out.println(word);
            }
        }
        SoupSolver solver = new SoupSolver(soup);
        solver.solvePuzzle();
    }
}
