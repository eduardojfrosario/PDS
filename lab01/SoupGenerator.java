import java.util.*;

public class SoupGenerator {
    private Soup soup;

    public SoupGenerator(Soup soup) {
        this.soup = soup;
    }

    public void generatePuzzle() {
        ArrayList<String> puzzle = new ArrayList<>(Collections.nCopies(15, "_".repeat(15)));
        Random rand = new Random();

        for (String word : soup.getWords()) {
            boolean placed = false;
            boolean updated = false;
            int count = 0;

            while (!placed && count < 1800) {

                boolean possible = true;

                int i = rand.nextInt(15);
                int j = rand.nextInt(15);
                int size = word.length();
                int puzzleSize = soup.getPuzzleSize();

                ArrayList<Directions> possibleDirections = new ArrayList<>();

                for (Directions direction : Directions.values()) {

                    if (i + (direction.getDirection()[0] * (size - 1)) < 0 || i + (direction.getDirection()[0] * (size - 1)) >= puzzleSize
                            || j + (direction.getDirection()[1] * (size - 1)) >= puzzleSize || j + (direction.getDirection()[1] * (size - 1)) < 0)
                        continue;

                    possibleDirections.add(direction);
                }

                if (!possibleDirections.isEmpty()) {
                    int index = rand.nextInt(possibleDirections.size());
                    int[] x = new int[size];
                    int[] y = new int[size];
                    Directions direction = possibleDirections.get(index);

                    for (int charIndex = 0; charIndex < size; charIndex++) {
                        x[charIndex] = i + (direction.getDirection()[0] * charIndex);
                        y[charIndex] = j + (direction.getDirection()[1] * charIndex);
                        String puzzleLine = puzzle.get(y[charIndex]);
                        char puzzleChar = puzzleLine.charAt(x[charIndex]);
                        char wordChar = word.charAt(charIndex);
                        if (puzzleChar != '_' && wordChar != puzzleChar) {
                            possible = false;
                        }
                    }

                    if (possible) {
                        for (int charIndex = 0; charIndex < size; charIndex++) {
                            char[] line = puzzle.get(y[charIndex]).toCharArray();
                            line[x[charIndex]] = word.toLowerCase().charAt(charIndex);
                            puzzle.set(y[charIndex], new String(line));
                        }
                        placed = true;
                        updated = true;
                    }
                }

                if (!updated)
                    count++;

            }
        }
        soup.setPuzzle(puzzle);
        fillPuzzle();
    }

    private void fillPuzzle() {
        Random rand = new Random();


        for (int i = 0; i < soup.getPuzzleSize(); i++) {
            String line = soup.getPuzzle().get(i);
            char[] lineArray = line.toCharArray();

            for (int j = 0; j < lineArray.length; j++) {
                char character = lineArray[j];

                if (character == '_') {
                    lineArray[j] = (char) (rand.nextInt(26) + 'a');
                }
            }
            line = new String(lineArray);
            soup.getPuzzle().set(i, line);
        }
    }
}
