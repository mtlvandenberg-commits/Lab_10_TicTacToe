import java.util.Scanner;

public class TicTacToe
{
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];
    private static String currentPlayer;
    private static int moveCount;
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        boolean keepPlaying = true;
        System.out.println("Welcome to Tic Tac Toe!");
        while (keepPlaying)
        {
            clearBoard();
            currentPlayer = "X";
            moveCount = 0;
            boolean gameOver = false;
            while (!gameOver)
            {
                display();
                System.out.println("Player " + currentPlayer + ", it's your turn.");
                int row = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, 3) - 1;
                int col = SafeInput.getRangedInt(in, "Enter column (1-3): ", 1, 3) - 1;
                while (!isValidMove(row, col))
                {
                    System.out.println("That spot is already taken! Please choose another.");
                    row = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, 3) - 1;
                    col = SafeInput.getRangedInt(in, "Enter column (1-3): ", 1, 3) - 1;
                }

                // Record the move
                board[row][col] = currentPlayer;
                moveCount++;
                if (moveCount >= 5 && isWin(currentPlayer))
                {
                    display();
                    System.out.println("Player " + currentPlayer + " WINS!1");
                    gameOver = true;
                }
                else if (isTie())
                {
                    display();
                    System.out.println("It's a TIE!");
                    gameOver = true;
                }
                else
                {
                    // Toggle player
                    if (currentPlayer.equals("X"))
                        currentPlayer = "O";
                    else
                        currentPlayer = "X";
                }
            }
            keepPlaying = SafeInput.getYNConfirm(in, "Play again? (Y/N): ");
        }

        System.out.println("Thanks for playing Tic Tac Toe. Goodbye!");
        in.close();
    }
    // Sets all board positions to a single space " "
    private static void clearBoard()
    {
        for (int row = 0; row < ROWS; row++)
        {
            for (int col = 0; col < COLS; col++)
            {
                board[row][col] = " ";
            }
        }
    }
    private static void display()
    {
        System.out.println();
        System.out.println("   1   2   3 ");
        for (int row = 0; row < ROWS; row++)
        {
            System.out.print((row + 1) + " ");  // Row header (1, 2, 3)
            for (int col = 0; col < COLS; col++)
            {
                System.out.print(" " + board[row][col] + " ");
                if (col < COLS - 1)
                    System.out.print("|");
            }
            System.out.println();
            if (row < ROWS - 1)
                System.out.println("  ---+---+---");
        }
        System.out.println();
    }
    private static boolean isValidMove(int row, int col)
    {
        // We assume row and col are in range because SafeInput restricted them.
        return board[row][col].equals(" ");
    }

    // Overall win check: row, column, or diagonal
    private static boolean isWin(String player)
    {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    // Checks rows for a win for the specified player
    private static boolean isRowWin(String player)
    {
        for (int row = 0; row < ROWS; row++)
        {
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player))
            {
                return true;
            }
        }
        return false;
    }

    // Checks columns for a win for the specified player
    private static boolean isColWin(String player)
    {
        for (int col = 0; col < COLS; col++)
        {
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player)
    {
        // Main diagonal: (0,0), (1,1), (2,2)
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
        {
            return true;
        }

        // Other diagonal: (0,2), (1,1), (2,0)
        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player))
        {
            return true;
        }

        return false;
    }


    private static boolean isTie()
    {
        if (moveCount < ROWS * COLS)
        {
            return false; // still empty spaces
        }

        return !isWin("X") && !isWin("O");
    }
}
