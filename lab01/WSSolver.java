import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class WSSolver {
    public static void main(String[] args) throws IOException {
        assert (args.length == 1); // há 1 argumento
        File file = new File(args[0]);
        ArrayList<String> puzzle = new ArrayList<>();
        ArrayList<Word> solutions = new ArrayList<>();
        ArrayList<String> words = new ArrayList<>();

        Soup soup = new Soup(puzzle, 15, solutions, words);
        SoupFile.readPuzzleFile(file, soup);
        SoupSolver solver = new SoupSolver(soup);
        solver.solvePuzzle();
        SoupFile.writeSolutionToFile(file, soup);
    }
}