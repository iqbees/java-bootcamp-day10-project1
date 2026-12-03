import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        boolean playerTurn = true;
        int computerScore = 0;
        int playerScore = 0;
        int round = 1;

        System.out.println("Would you like to play:");
        System.out.println("1. One round");
        System.out.println("2. 3 rounds (First to score 2)");

        System.out.print("Choose an option: ");
        int option;
        try {
            option = in.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("The option should be a number.");
            return;
        }

        displayBoard(board);

        while (true) {
            if (playerTurn) {
                // player turn

                System.out.println("It's your turn!");

                int pos;
                int row;
                int col;
                while (true) {
                    System.out.print("Choose a position (1-9): ");

                    try {
                        pos = in.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("The position should be a number.");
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

                System.out.println("It's computer turn!");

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

            if (winner != ' ') {
                if (option == 2) { // best of 3
                    if (winner == 'X') {
                        computerScore++;

                        if (computerScore == 2) {
                            System.out.println("===========================");
                            System.out.println("Computer won the game!");
                            System.out.println("===========================");
                            break;
                        } else {
                            System.out.println("===========================");
                            System.out.println("Computer won round " + round);
                            System.out.println("Your score: " + playerScore);
                            System.out.println("Computer score: " + computerScore);
                            System.out.println("===========================");
                            round++;
                        }
                    } else {
                        playerScore++;

                        if (playerScore == 2) {
                            System.out.println("===========================");
                            System.out.println("You won the game!");
                            System.out.println("===========================");
                            break;
                        } else {
                            System.out.println("===========================");
                            System.out.println("You won round " + round);
                            System.out.println("Your score: " + playerScore);
                            System.out.println("Computer score: " + computerScore);
                            System.out.println("===========================");
                            round++;
                        }
                    }

                    // reset the state if it is a round win
                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            board[i][j] = ' ';
                        }
                    }
                    playerTurn = true;
                    System.out.println("Round " + round + " started");

                    displayBoard(board);
                } else { // one round
                    if (winner == 'X') {
                        System.out.println("===========================");
                        System.out.println("Computer won the game!");
                        System.out.println("===========================");
                    } else {
                        System.out.println("===========================");
                        System.out.println("You won the game!");
                        System.out.println("===========================");
                    }

                    break;
                }
            }
        }
    }

    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 0) {
                    System.out.print(board[i][j] + " |");
                } else if (j == 1) {
                    System.out.print(" " + board[i][j] + " |");
                } else {
                    System.out.print(" " + board[i][j]);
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
}
