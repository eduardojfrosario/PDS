import java.util.ArrayList;

public class Soup {
    private ArrayList<String> puzzle;
    private int puzzleSize;
    private ArrayList<Word> solutions;
    private ArrayList<String> words;

    public Soup(ArrayList<String> puzzle, int puzzle_size, ArrayList<Word> solutions, ArrayList<String> words) {
        this.puzzle = puzzle;
        this.puzzleSize = puzzle_size;
        this.solutions = solutions;
        this.words = words;
    }

    public ArrayList<String> getPuzzle() {
        return puzzle;
    }

    public ArrayList<Word> getSolutions() {
        return solutions;
    }

    public int getPuzzleSize() {
        return puzzleSize;
    }

    public ArrayList<String> getWords() {
        return words;
    }

    public void setPuzzle(ArrayList<String> puzzle) {
        this.puzzle = puzzle;
    }

    public void setPuzzleSize(int puzzleSize) {
        this.puzzleSize = puzzleSize;
    }

    public void setSolutions(ArrayList<Word> solutions) {
        this.solutions = solutions;
    }

    public void setWords(ArrayList<String> words) {
        this.words = words;
    }
}
