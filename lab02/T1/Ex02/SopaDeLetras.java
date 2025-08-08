package Ex02;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class SopaDeLetras implements SopaDeLetrasInterface {

    private int size;
    private char[][] grid;
    private List<String> words;
    private final Random random = new Random();
    private final FileUtilities fileUtilities = new FileUtilities();

    public SopaDeLetras(int size) {
        this.size = size;
        this.grid = new char[size][size];
    }
    
    public int getSize() {
        return size;
    }

    public char[][] getGrid() {
        return grid;
    }

    public void generateSopaDeLetras(List<String> words) {
        this.words = words;
        initializeGrid();
        placeWords(this.words);
        fillEmptySpaces();
    }

    private void initializeGrid() {
        for (char[] row : grid) {
            Arrays.fill(row, '-');
        }
    }

    private void placeWords(List<String> words) {
        for (String word : words) {
            boolean placed = false;
            int attempts = 125;

            while (!placed && attempts > 0) {
                int row = random.nextInt(size);
                int col = random.nextInt(size);
                Direction direction = Direction.values()[random.nextInt(Direction.values().length)];

                if (canPlaceWord(word.toLowerCase(), row, col, direction)) {
                    insertWord(word.toLowerCase(), row, col, direction);
                    placed = true;
                    break;
                }
                attempts--;
            }
            if (!placed) {
                System.out.println("Não foi possível colocar a palavra " + word);
            }
        }
    }

    private boolean canPlaceWord(String word, int row, int col, Direction direction) {
        int r = row, c = col;
        for (char letter : word.toCharArray()) {
            if (r < 0 || r >= size || c < 0 || c >= size || (grid[r][c] != '-' && grid[r][c] != letter)) {
                return false;
            }
            r += direction.dx;
            c += direction.dy;
        }
        return true;
    }

    private void insertWord(String word, int row, int col, Direction direction) {
        int r = row, c = col;
        for (char letter : word.toCharArray()) {
            grid[r][c] = letter;
            r += direction.dx;
            c += direction.dy;
        }
    }

    private void fillEmptySpaces() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == '-') {
                    grid[i][j] = (char) ('a' + random.nextInt(26));
                }
            }
        }
    }

    public void printGrid() {
        for (char[] row : grid) {
            System.out.println(new String(row));
        }
    }
    public void printWords() {
        for (String word : words) {
            System.out.println(word);
        }
    }

    public int saveToFile(String filename) {
       return fileUtilities.saveToFile(filename, grid, words);
    }

}

