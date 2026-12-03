import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        char[][] board = new char[3][3];

        resetBoard(board);

        boolean playerTurn = true;
        int computerScore = 0;
        int playerScore = 0;

        displayBoard(board);

        int gameMode;
        try {
            System.out.println("Choose a game mode:");
            System.out.println("1. Play one round");
            System.out.println("2. Play 3 rounds");
            gameMode = in.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number.");
            return;
        }
        
        if (gameMode != 1 && gameMode != 2) {
            System.out.println("Game mode should be either 1 or 2.");
            return;
        }

        boolean isBo3 = gameMode == 2;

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
                        System.out.println("The position should be a number.");
                        in.next();
                        continue;
                    }

                    if (pos < 1 || pos > 9) {
                        System.out.println("The position should be between 1-9.");
                        continue;
                    }

                    pos -= 1; // to convert it to index

                    row = pos / 3;
                    col = pos % 3;

                    if (board[row][col] != ' ') {
                        System.out.println("This position is already occupied.");
                        continue;
                    }

                    break;
                }

                board[row][col] = 'O';
                displayBoard(board);

                playerTurn = false;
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

            // three possibilities either computer wins, player wins, or it is a draw
            if (winner == 'X') {
                System.out.println("Computer won!");

                if (isBo3) {
                    computerScore++;

                    printScore(playerScore, computerScore);

                    if (computerScore == 2) {
                        break;
                    } else {
                        resetBoard(board);
                        playerTurn = true;
                        displayBoard(board);
                    }
                } else {
                    break;
                }
            } else if (winner == 'O') {
                System.out.println("You won!");

                if (isBo3) {
                    playerScore++;

                    printScore(playerScore, computerScore);

                    if (playerScore == 2) {
                        break;
                    } else {
                        resetBoard(board);
                        playerTurn = true;
                        displayBoard(board);
                    }
                } else {
                    break;
                }
            } else if (isDraw(board)) {
                System.out.println("It's a draw!");

                if (isBo3) {
                    printScore(playerScore, computerScore);
                } else {
                    break;
                }
            }
        }
    }

    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 1) {
                    System.out.print(" | " + board[i][j] + " | ");
                } else {
                    System.out.print(board[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static char getWinner(char[][] board) {
        // check rows and columns
        for (int i = 0; i < 3; i++) {
            // check columns
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i];
            }

            // check rows
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }

        // check diagonal
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }

        // check cross diagonal
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' ';
    }

    public static boolean isDraw(char[][] board) {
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

    public static void printScore(int playerScore, int computerScore) {
        System.out.println("=============");
        System.out.println("Your Score: " + playerScore);
        System.out.println("Computer Score: " + computerScore);
        System.out.println("=============");
    }
}
