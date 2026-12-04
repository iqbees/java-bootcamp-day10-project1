import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("===========================");
        System.out.println("      TIC TAC TOE GAME");
        System.out.println("===========================");

        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Challenge the computer and see how many games you can win.");
        System.out.print("Press ENTER to start the game...");

        in.nextLine();

        char[][] board = new char[3][3];

        resetBoard(board);

        boolean playerTurn = true;
        int computerScore = 0;
        int playerScore = 0;
        int draws = 0;

        displayBoard(board);

        while (true) {
            if (playerTurn) {
                // player turn

                int pos;
                int row;
                int col;
                while (true) {
                    System.out.print("Choose a position (1-9): ");

                    try {
                        pos = in.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a number only");
                        in.next();
                        continue;
                    }

                    if (pos < 1 || pos > 9) {
                        System.out.println("Please choose a position between 1-9");
                        continue;
                    }

                    pos -= 1; // to convert it to index

                    row = pos / 3;
                    col = pos % 3;

                    if (board[row][col] != ' ') {
                        System.out.println("This position is already occupied");
                        continue;
                    }

                    board[row][col] = 'O';
                    displayBoard(board);

                    playerTurn = false;

                    break;
                }
            } else {
                // computer turn

                while (true) {
                    // generate a random number between 0-8
                    int randomNumber = (int) (Math.random() * 9);

                    int row = randomNumber / 3;
                    int col = randomNumber % 3;

                    if (board[row][col] != ' ') {
                        continue;
                    }

                    System.out.println("Computer chose: " + (randomNumber + 1));

                    board[row][col] = 'X';
                    displayBoard(board);

                    playerTurn = true;

                    break;
                }
            }

            // determine winner
            char winner = getWinner(board);
            boolean roundFinished = false;

            // three possibilities either computer wins, player wins, or it is a draw
            if (winner == 'X') {
                System.out.println("===========================");
                System.out.println("      COMPUTER WINS");
                System.out.println("===========================");
                computerScore++;
                roundFinished = true;
            } else if (winner == 'O') {
                System.out.println("===========================");
                System.out.println("      YOU WON");
                System.out.println("===========================");
                playerScore++;
                roundFinished = true;
            } else if (isBoardFull(board)) {
                System.out.println("===========================");
                System.out.println("      DRAW");
                System.out.println("===========================");
                draws++;
                roundFinished = true;
            }

            if (roundFinished) {
                System.out.print("Do you want to play another round (yes/no)? ");
                in.nextLine();
                String ans = in.nextLine();

                if (ans.equalsIgnoreCase("no")) {
                    showResults(playerScore, computerScore, draws);
                    break;
                }

                // reset state for new round
                resetBoard(board);
                playerTurn = true;
                displayBoard(board);
            }
        }
    }

    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    System.out.print(i * 3 + j + 1);
                } else {
                    System.out.print(board[i][j]);
                }

                if (j < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println("\n─────────");
        }
    }

    public static char getWinner(char[][] board) {
        // check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i];
            }

            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }

        // check first diagonal
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }

        // check second diagonal
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' ';
    }

    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void resetBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public static void showResults(int playerScore, int computerScore, int draws) {
        System.out.println("===========================");
        System.out.println("      FINAL RESULTS");
        System.out.println("===========================");

        System.out.println("Computer wins : " + computerScore);
        System.out.println("Your wins : " + playerScore);
        System.out.println("Draws : " + draws);

        System.out.println("GGs!");
    }
}
