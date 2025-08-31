import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Game class.
 * 
 * @author Steven Saleeb
 * @author Mina Abdel-Masih
 * @author Andrew Myrick
 * @author Wali Viqas
 */
public class GameTest {

    /** The Game instance */
    private Game game;

    /** The first Player */
    private Player player1;

    /** The second Player */
    private Player player2;

    /**
     * Sets up a new Game and two Players before each test.
     */
    @BeforeEach
    public void setUp() {
        player1 = new Player("Alice", 'X');
        player2 = new Player("Bob", 'O');
        game = new Game();
        game.playGameWithPlayers(player1, player2, 3); // maxConnected = 3
    }

    /**
     * Tests placing a piece in a valid column.
     */
    @Test
    public void testPutPieceValidColumn() {
        assertTrue(game.putPiece(0), "Should allow placing piece in empty column");
    }

    /**
     * Tests placing a piece in a full column.
     */
    @Test
    public void testPutPieceInFullColumn() {
        // Assuming 3 rows for maxConnected = 3
        game.putPiece(0);
        game.alternatePlayer();
        game.putPiece(0);
        game.alternatePlayer();
        game.putPiece(0);

        assertFalse(game.putPiece(0), "Should not allow placing piece in full column");
    }

    /**
     * Tests that alternatePlayer switches from player1 to player2.
     */
    @Test
    public void testAlternatePlayerToPlayer2() {
        game.alternatePlayer();
        assertEquals(player2, getCurrentPlayer(), "Should switch to player2");
    }

    /**
     * Tests that alternatePlayer switches back to player1.
     */
    @Test
    public void testAlternatePlayerToPlayer1() {
        game.alternatePlayer(); // player2
        game.alternatePlayer(); // back to player1
        assertEquals(player1, getCurrentPlayer(), "Should switch back to player1");
    }

    /**
     * Tests isGameOver returns true when there is a win.
     */
    @Test
    public void testIsGameOverWin() {
        game.putPiece(0);
        game.putPiece(1);
        game.putPiece(0);
        game.putPiece(1);
        game.putPiece(0); // win

        assertTrue(game.isGameOver(), "Should return true for game over (win)");
    }

    /**
     * Tests isGameOver returns true when there is a draw.
     */
    @Test
    public void testIsGameOverDraw() {
        // Fill 3x3 board without a win
        game.putPiece(0); game.alternatePlayer();
        game.putPiece(1); game.alternatePlayer();
        game.putPiece(2); game.alternatePlayer();
        game.putPiece(0); game.alternatePlayer();
        game.putPiece(1); game.alternatePlayer();
        game.putPiece(2); game.alternatePlayer();
        game.putPiece(0); game.alternatePlayer();
        game.putPiece(1); game.alternatePlayer();
        game.putPiece(2);

        assertTrue(game.checkDraw(), "Should detect a draw");
        assertTrue(game.isGameOver(), "Should return true for game over (draw)");
    }

    /**
     * Tests checkWin detects a vertical win.
     */
    @Test
    public void testCheckWinVertical() {
        game.putPiece(0);
        game.putPiece(1);
        game.putPiece(0);
        game.putPiece(1);
        game.putPiece(0);

        assertTrue(game.checkWin(), "Should detect vertical win");
    }

    /**
     * Tests checkWin returns false when there is no win.
     */
    @Test
    public void testCheckWinFalse() {
        game.putPiece(0);
        game.putPiece(1);
        game.putPiece(2);

        assertFalse(game.checkWin(), "Should return false if no win yet");
    }

    /**
     * Tests checkDraw returns true when board is full and no one wins.
     */
    @Test
    public void testCheckDrawTrue() {
        // fill 3x3 grid with no winning combination
        game.putPiece(0); game.alternatePlayer();
        game.putPiece(1); game.alternatePlayer();
        game.putPiece(2); game.alternatePlayer();
        game.putPiece(0); game.alternatePlayer();
        game.putPiece(1); game.alternatePlayer();
        game.putPiece(2); game.alternatePlayer();
        game.putPiece(0); game.alternatePlayer();
        game.putPiece(1); game.alternatePlayer();
        game.putPiece(2);

        assertTrue(game.checkDraw(), "Should return true for draw");
    }

    /**
     * Tests checkDraw returns false when the board is not full.
     */
    @Test
    public void testCheckDrawFalse() {
        game.putPiece(0);
        assertFalse(game.checkDraw(), "Should return false when board not full");
    }
}