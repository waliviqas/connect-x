import java.util.Scanner;

/**
 * The Game class manages the flow of a Connect 4 game.
 * It hadles the setupd of players and the board, alternating turns, 
 * player pieces, and checks for a win or draw.
 * 
 * @author Wali Viqas
 */
public class Game {

    /** The current player */
    private Player currentPlayer;
    
    /** The first player */
    private Player player1;

    /** The second player */
    private Player player2;

    /** The game board */
    private Board board;

    /** Scanner for user input */
    private Scanner scanner = new Scanner(System.in);

    /**
     * Starts and manages the main game loop for Connect 4.
     * Handles user input for column selection, displays the board,
     * checks for win/dra, and alternates players
     */
    public void playGame(){
        System.out.println("Welcome to Connect 4!");
        System.out.print("Enter how many pieces to connect (2–7): ");
        int maxConnected = scanner.nextInt();
        scanner.nextLine();
        board = new Board(0, 0, maxConnected);
        System.out.print("Enter name for Player 1: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter name for Player 2: ");
        String name2 = scanner.nextLine();
        player1 = new Player(name1, 'X');
        player2 = new Player(name2, 'O');
        currentPlayer = player1;

        board.displayBoard();
        while (!isGameOver()) {
            System.out.print(currentPlayer.getName() + " (" + 
                currentPlayer.getSymbol() + "), choose a column: ");
            int col = scanner.nextInt() - 1;

            if (!putPiece(col)) {
                System.out.println("Column is full or invalid. Try again.");
                continue;
            }

            board.displayBoard();

            if (checkWin()) {
                System.out.println(currentPlayer.getName() + " wins!");
                return;
            }

            if (checkDraw()) {
                System.out.println("It's a draw!");
                return;
            }

            alternatePlayer();
        }
    }

    /**
     * Puts into place the current player's symbol in the given column.
     * 
     * @param col the column to place the piece
     * @return true if the piece was successfully placed, false if column is full
     */
    public boolean putPiece(int col){
        return board.updateBoard(col, currentPlayer.getSymbol());
 
    }

    /**
     * Switches the current player to the other player
     */
    public void alternatePlayer(){
        if (currentPlayer == player1) {
            currentPlayer = player2;
        }
        else {
            currentPlayer = player1;
        }
    }

    
    /**
     * Determines whether the game is over due to win or draw
     * 
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver(){
        return checkWin() || checkDraw();
    }

    /**
     * Checks if the current player has won the game.
     * A win occurs when the current player connects the required number
     * of pieces vertically, horizontally, or diagonally.
     * 
     * @return true if the current player won and false otherwise
     */
    public boolean checkWin() {
        char[][] grid = board.getGrid();
        int rows = board.getRows();
        int cols = board.getCols();
        int max = board.getMaxConnected();
        char symbol = currentPlayer.getSymbol();

        // horizontal
        for (int r = 0; r < rows; r++) {
            int count = 0;
            for (int c = 0; c < cols; c++) {
                count = (grid[r][c] == symbol) ? count + 1 : 0;
                if (count >= max) return true;
            }
        }

        // vertical
        for (int c = 0; c < cols; c++) {
            int count = 0;
            for (int r = 0; r < rows; r++) {
                count = (grid[r][c] == symbol) ? count + 1 : 0;
                if (count >= max) return true;
            }
        }

        // diagonal top left to bottom right
        for (int r = 0; r <= rows - max; r++) {
            for (int c = 0; c <= cols - max; c++) {
                int count = 0;
                for (int k = 0; k < max; k++) {
                    if (grid[r + k][c + k] == symbol) {
                        count++;
                        if (count == max) return true;
                    } else break;
                }
            }
        }

        // diagonal bottom left to top right
        for (int r = max - 1; r < rows; r++) {
            for (int c = 0; c <= cols - max; c++) {
                int count = 0;
                for (int k = 0; k < max; k++) {
                    if (grid[r - k][c + k] == symbol) {
                        count++;
                        if (count == max) return true;
                    } else break;
                }
            }
        }

        return false;
    }
    

    
    /**
     * Checks if the game is a draw, the board is full and no one has won
     * 
     * @return true if the board was full and nobody won, false otherwise
     */
    public boolean checkDraw(){
        return board.isBoardFull();
    }

    /**
    * Sets up the players and board, then starts the game.
    * @param p1 First player
    * @param p2 Second player
    * @param maxConnected Number of pieces to connect to win
    */
    public void playGameWithPlayers(Player p1, Player p2, int maxConnected) {
        this.player1 = p1;
        this.player2 = p2;
        this.currentPlayer = player1;
        this.board = new Board(0, 0, maxConnected);
        playGame();
    }
}