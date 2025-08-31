/**
 * Represents a player in the Connect Four game.
 * Each player has a name, symbol (x or O), and a count of pieces played.
 * 
 * @author Wali Viqas
 */
public class Player {
    
    /** Name of the player */
    private String name;

    /** Symbol representing the player on the board */
    private char symbol;

    /** Number of pieces the player has played */
    private int pieceCount;

    /**
     * Constructs a new Player with the given name and symbol
     * Initializes the piece count to 0
     * 
     * @param name the name of the player
     * @param symbol the character symbol representing the player
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
        this.pieceCount = 0;
    }

    /**
     * Returns the name of the player
     * 
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the symbol representing the player
     * 
     * @return the player's symbol
     */
    public char getSymbol () {
        return symbol;
    }

    /**
     * Increments the count of pieces the player has placed by 1.
     * 
     * @return the current piece count before the increment
     */
    public int incrementPieceCount() {
        return pieceCount++;
    }

    /**
     * Resets the piece count to zero.
     */
    public void resetPieceCount() {
        pieceCount = 0;
    }

    /**
     * Returns the amount of pieces the player has played
     * 
     * @return pieceCount
     */
    public int getPieceCount() {
        return pieceCount;
    }

    
}