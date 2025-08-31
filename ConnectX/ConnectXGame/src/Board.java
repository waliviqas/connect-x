/**
 * The board class will control how the board works, as it initially sets it up then 
 * continously updates it throughout the game.
 * 
 * @author Wali Viqas
 */
public class Board {

    /** Number of rows and columns for the game with 2 connected pieces to win */
    public static final int SIZE_2 = 4;

    /** Number of rows and columns for the game with 3 connected pieces to win */
    public static final int SIZE_3 = 6;

    /** Number of rows and columns for the game with 4 connected pieces to win */
    public static final int SIZE_4 = 8;

    /** Number of rows and columns for the game with 5 connected pieces to win */
    public static final int SIZE_5 = 10;

    /** Number of rows and columns for the game with 6 connected pieces to win */
    public static final int SIZE_6 = 12;

    /** Number of rows and columns for the game with 7 connected pieces to win */
    public static final int SIZE_7 = 14;

    /** The fourth case */
    public static final int CASE_4 = 4;

    /** The fifth case */
    public static final int CASE_5 = 5;

    /** The sixth case */
    public static final int CASE_6 = 6;

    /** The seventh case */
    public static final int CASE_7 = 7;

    /** The max amount of pieces that can be connected */
    public static final int MAX_CONNECTED = 7;



    /** A 2D array that holds the game pieces */
    private char grid[][];

    /** Number of rows in the grid */
    private int rows;

    /** Number of columns in the grid */ 
    private int cols;

    /** The max amount of connected pieces to win the game  */
    private int maxConnected;

    /**
     * Creates a board based on the number of connected pieces needed  to win the game
     * @param rows the number of rows
     * @param cols the number of columns
     * @param maxConnected the number of connected pieces needed to win
     * @throws IllegalArgumentException if maxConnected is not between 2 and 7
     */
    public Board(int rows, int cols, int maxConnected){
        if(maxConnected < 2 || maxConnected > MAX_CONNECTED){
            throw new IllegalArgumentException("Connected pieces must be between 2 and 7.");
        }

        this.maxConnected = maxConnected;
        
        switch (maxConnected) {
            case 2:  this.rows = SIZE_2; 
            this.cols = SIZE_2; 
            break;
            case 3: this.rows = SIZE_3; 
            this.cols = SIZE_3; 
            break;
            case CASE_4: this.rows = SIZE_4; 
            this.cols = SIZE_4; 
            break;
            case CASE_5: this.rows = SIZE_5; 
            this.cols = 10; 
            break;
            case CASE_6: this.rows = SIZE_6; 
            this.cols = SIZE_6; 
            break;
            case CASE_7: this.rows = SIZE_7; 
            this.cols = SIZE_7; 
            break;
            default: this.rows = SIZE_4; 
            this.cols = SIZE_4; 
        }

        grid = new char[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                grid[i][j] = '-';
            }
        }
        
    }

    /**
     * Displays the current game board
     * It shows all the rows and columns with their current values
     */
    public void displayBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Places the player's symbol in the chosen column, if there is space
     * The piece will fall to the lowest empty row in that column
     * @param col The column where the player will put his piece
     * @param symbol the symbol the player will be playing with like 'X' or 'O'
     * @return true if the piece was placed successfully, false if the column is full or invalid
     */
    public boolean updateBoard(int col, char symbol) {
        if (col < 0 || col >= cols || isColumnFull(col)) {
            return false;
        }

        for (int i = rows - 1; i >= 0; i--) {
            if (grid[i][col] == '-') {
                grid[i][col] = symbol;
                return true;
            }
        }
        return false;
    }

    /** 
     * checks if the column is full
     * @param col is the column number
     * @return true if it is full
     */
    public boolean isColumnFull(int col){
        return grid[0][col] != '-';
    }

    /**
     * Checks if the entire board is full
     * @return true if the entire board is full , false if it is not
     */
    public boolean isBoardFull(){
        for (int j = 0; j < cols; j++) {
            if (!isColumnFull(j)) {
                return false;
            }
        }
        return true;
    } 

    /**
     * Returns the state if the board in a 2D array
     * @return the grid of the pieces
     */
    public char[][] getGrid(){
        return grid;
    }

    /**
     * Gets how many pieces is needed from the player to win
     * @return the max number of connected pieces
     */
    public int getMaxConnected(){
        return maxConnected;
    }

    /**
     * Gets the number of rows in the board
     * @return number of rows
     */
    public int getRows(){
        return rows;
    }

    /**
     * Gets the number of columns in the board
     * @return number of columns
     */
    public int getCols(){
        return cols;
    }
}