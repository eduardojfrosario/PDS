public class JGaloGame implements JGaloInterface{
    // atributos -> matriz, jogador, jogadas
    char[][] matriz = new char[3][3];
    int jogadas = 0;
    char jogador = 'X';
    

    public char currentPlayer() {
        return jogador;
    }

    public boolean play(int lin, int col) {
        // verificar se está vazia
        if (matriz[lin-1][col-1] == '\0') {
            matriz[lin-1][col-1] = jogador;
            jogadas++;
            jogador = (jogador == 'X') ? 'O' : 'X';
            return true;
        }
        return false;
    }

    public boolean finished() {
        return result() != '\0';
    }

    public char result() {
        for (int i=0; i<3; i++) {
            // verificar horizontalmente
            if (matriz[i][0] != '\0' && matriz[i][1] == matriz[i][0] && matriz[i][2] == matriz[i][0]) {
                return matriz[i][0];
            }

            // verifica verticalmente
            if (matriz[0][i] != '\0' && matriz[1][i] == matriz[0][i] && matriz[2][i] == matriz[0][i]) {
                return matriz[0][i];
            }
        }

        // verifica diagonais
        if (matriz[0][0] != '\0' && matriz[1][1] == matriz[0][0] && matriz[2][2] == matriz[0][0]) {
            return matriz[0][0];
        }

        if (matriz[0][2] != '\0' && matriz[1][1] == matriz[0][2] && matriz[2][0] == matriz[0][2]) {
            return matriz[0][2];
        }

        // se empate (tudo preenchido) -> ' ', se não acabou -> '\0'
        return (jogadas == 9) ? ' ' : '\0';
    }
}
