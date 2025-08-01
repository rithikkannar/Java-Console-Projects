package Game;

import java.util.Scanner;

public class TicTacToe {

    static char[] board;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer;
        String playAgain;

        do {
            board = new char[] {'1','2','3','4','5','6','7','8','9'};
            currentPlayer = 'X';
            int moves = 0;
            boolean gameEnded = false;

            while (!gameEnded) {
                printBoard();
                System.out.print("Player " + currentPlayer + ", enter a position (1-9): ");
                int pos = sc.nextInt();

                if (pos < 1 || pos > 9 || board[pos - 1] == 'X' || board[pos - 1] == 'O') {
                    System.out.println("Invalid move. Try again.");
                    continue;
                }

                board[pos - 1] = currentPlayer;
                moves++;

                if (checkWin(currentPlayer)) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameEnded = true;
                } else if (moves == 9) {
                    printBoard();
                    System.out.println("It's a draw!");
                    gameEnded = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().toLowerCase();

        } while (playAgain.equals("y"));

        System.out.println("Thanks for playing!");
        sc.close();
    }

    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 9; i += 3) {
            System.out.println(" " + board[i] + " | " + board[i+1] + " | " + board[i+2]);
            if (i < 6) System.out.println("---|---|---");
        }
        System.out.println();
    }

    static boolean checkWin(char player) {
        int[][] winPositions = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
        };

        for (int[] pos : winPositions) {
            if (board[pos[0]] == player && board[pos[1]] == player && board[pos[2]] == player) {
                return true;
            }
        }

        return false;
    }
}
