public class SoupSolver {
    private Soup soup;

    public SoupSolver(Soup soup) {
        this.soup = soup;
    }

    public Soup getSoup() {
        return soup;
    }

    public void setSoup(Soup soup) {
        this.soup = soup;
    }

    public void solvePuzzle() {
        for (String word : this.soup.getWords()) { //iterar pelas palavras
            boolean isInPuzzle = false;
            int size = this.soup.getPuzzleSize();

            for (Directions direction : Directions.values()) {
                int[] direction_vector = direction.getDirection();

                for (int linha = 0; linha < size; linha++) { //para cada palavra vamos ver as linhas do puzzle
                    if (linha + (direction_vector[0] * (word.length() - 1)) < 0
                            || linha + (direction_vector[0] * (word.length() - 1)) >= size)
                        continue;

                    for (int col = 0; col < size; col++) { // para cada linha vamos ver cada coluna

                        if (col + (direction_vector[1] * (word.length() - 1)) < 0
                                || col + (direction_vector[1] * (word.length() - 1)) >= size)
                            continue;

                        StringBuilder resolution = new StringBuilder();

                        for (int letter = 0; letter < word.length(); letter++) { // vai andar na direção o numero de vezes da palavra
                            int x = col + letter * direction_vector[1];
                            int y = linha + letter * direction_vector[0];
                            resolution.append(this.soup.getPuzzle().get(y).charAt(x));
                        }

                        if (resolution.toString().equals(word.toLowerCase())) { // a palavra foi encontrada
                            Word solution = new Word(word, word.length(), col, linha, direction);
                            this.soup.getSolutions().add(solution);
                            isInPuzzle = true;
                            break;
                        }

                    }

                    if (isInPuzzle) { // não é preciso voltar a procurar a palavra
                        break;
                    }
                }

                if (isInPuzzle) { // não é preciso voltar a procurar a palavra
                    break;
                }
            }
        }
    }
}
