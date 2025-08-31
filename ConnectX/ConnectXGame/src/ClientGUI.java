import java.util.Scanner;

/**
 * The Client class is the entry point for the Connect 4 game.
 * It handles the user input to use the players and game settings.
 * 
 * @author Wali Viqas
 */
public class ClientGUI {

    /** The max amount of pieces that can be connected */
    public static final int MAX_CONNECTED = 7;
    
    /** The Game instance that controls game flow  */
    private static Game game = new Game();

    /** Scanner for reading user input */
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Entry point for the class.
     * Starts the game
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        startGame();
    }

    /** 
     * Prompts and returns a new Player object with user input
     * 
     * @return Player object
     */
    public static Player getPlayerInfo() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        System.out.print("Choose your symbol (single character): ");
        char symbol = scanner.nextLine().charAt(0);
        return new Player(name, symbol);
    }

    /**
     * Prompts user for number of pieces to connect (2 to 7)
     * 
     * @return valid maxConnected value
     */
    public static int getMaxConnected() {
        int max;
        while (true) {
            System.out.print("Enter how many pieces to connect (2-7): ");
            max = scanner.nextInt();
            scanner.nextLine(); 
            if (max >= 2 && max <= MAX_CONNECTED) {
                return max;
            }
            System.out.println("Invalid number. Please choose a number between 2 and 7.");
        }
    }

    /**
     * Initializes and runs the game
     */
    public static void startGame() {
        game.playGame(); 
    }
}