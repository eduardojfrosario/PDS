package Ex1;

import java.util.ArrayList;
import java.util.List;

public class JogoGalo implements JGaloInterface {

    private int moves;
    private char currentPlayer;
    List<List<Character>> tabuleiro = new ArrayList<>(3);

    char startPlayer = 'O';
    char secondPlayer = 'X';


    public JogoGalo (String[] args) {

        for (int i = 0; i < 3; i++) {
            List<Character> linha = new ArrayList<>(3);

            for (int j = 0; j < 3; j++) {
                linha.add(' '); //começar com ums string vazia
            }
            tabuleiro.add(linha);
        }

        if (args.length == 1 && args[0].equals("X")) {
            currentPlayer = 'X';
        } else {
            currentPlayer = 'O';
        }

        moves = 0;
    }

    @Override
    public char currentPlayer() {
        return currentPlayer;
    }

    private void mudarPlayer() {
        if (currentPlayer() == 'O') {
            currentPlayer = 'X';
        } else {
            currentPlayer = 'O';
        }
    }

    @Override
    public boolean play(int lin, int col) {
        if (lin < 1 || lin > 3 || col < 1 || col > 3 || tabuleiro.get(lin - 1).get(col - 1) != ' ') {
            return false;
        }

        tabuleiro.get(lin - 1).set(col - 1, currentPlayer);
        moves++;

        if (finished()) {
            return true;
        }

        mudarPlayer();
        return true;
    }

    public boolean verificarLinha() {

        for (int i = 0; i < tabuleiro.size(); i++) {
            if (tabuleiro.get(i).get(0) == tabuleiro.get(i).get(1) && tabuleiro.get(i).get(0) == tabuleiro.get(i).get(2) && tabuleiro.get(i).get(0) != ' ') {
                System.out.println("Erro linha");
                return true;
            }
        }
        return false;
    }

    public boolean verificarColuna() {

        for (int col = 0; col < tabuleiro.size(); col++) {
            if (tabuleiro.get(0).get(col) == tabuleiro.get(1).get(col) && tabuleiro.get(0).get(col) == tabuleiro.get(2).get(col) && tabuleiro.get(0).get(col) != ' ') {
                System.out.println("Erro coluna");
                return true;
            }
        }
        return false;
    }

    public boolean verificarDiagonal() {

        if (tabuleiro.get(0).get(0) == tabuleiro.get(1).get(1) && tabuleiro.get(0).get(0) == tabuleiro.get(2).get(2) && tabuleiro.get(0).get(0) != ' ' ||
                tabuleiro.get(0).get(2) == tabuleiro.get(2).get(0) && tabuleiro.get(0).get(2) == tabuleiro.get(1).get(1) && tabuleiro.get(0).get(2) != ' ') {
            System.out.println("Erro Diagonal");
            return true;
        }
        return false;
    }

    @Override
    public boolean finished() {
        if (verificarColuna() || verificarDiagonal() || verificarLinha() || moves == 9) {
            return true;
        }
        return false;
    }

    @Override
    public char result() {
        if (finished() && (verificarLinha() || verificarColuna() || verificarDiagonal())) {
            return currentPlayer();
        } else {
            return ' ';
        }
    }

}
