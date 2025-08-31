import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/** This class tests the Player Class.
 * @author Mina Abdel-Masih
 * @author Steven Saleeb
 * @author Wali Viqas
 * @author Andrew Myrick
 */

public class PlayerTest {

    /** Initiates a player object */
    private Player player;

    /** Creates a new player object with Alice, and symbol X */
    @BeforeEach
    public void setUp() {
        player = new Player("Alice", 'X');
    }

    /** Test getName method to see if it is the correct name */
    @Test
    public void testGetNameReturnsCorrectName() {
        assertEquals("Alice", player.getName());
    }

    /** Tests getName method to see if it is not the correct name */
    @Test
    public void testGetNameNotEqualToWrongName() {
        assertNotEquals("Bob", player.getName());
    }

    /** Tests getSymbol to see if the symbol is correct */
    @Test
    public void testGetSymbolReturnsCorrectSymbol() {
        assertEquals('X', player.getSymbol());
    }

    /** 
     * Tests getSymbol to test if the wrong  
     */
    @Test
    public void testGetSymbolNotEqualToWrongSymbol() {
        assertNotEquals('O', player.getSymbol());
    }

    /**
     * Tests that incrementPieceCount() 
     * increases pieceCount to 1.
     */
    @Test
    public void testIncrementPieceCountIncrementsCorrectly() {
        player.incrementPieceCount();
        assertEquals(1, player.getPieceCount());
    }

    /**
     * Tests multiple calls to incrementPieceCount().
     */
    @Test
    public void testMultipleIncrementPieceCount() {
        player.incrementPieceCount();
        player.incrementPieceCount();
        assertEquals(2, player.getPieceCount());
    }
     
    /**
     * Tests that resetPieceCount() sets the piece count back to 0.
     */
    @Test
    public void testResetPieceCountSetsToZero() {
        player.incrementPieceCount();
        player.resetPieceCount();
        assertEquals(0, player.getPieceCount());
    }

     /**
     * Tests resetPieceCount() after multiple increments.
     */
    @Test
    public void testResetPieceCountAfterMultipleIncrements() {
        player.incrementPieceCount();
        player.incrementPieceCount();
        player.resetPieceCount();
        assertEquals(0, player.getPieceCount());
    }

     /**
     * Tests that the initial piece count is zero.
     */
    @Test
    public void testGetPieceCountInitiallyZero() {
        assertEquals(0, player.getPieceCount());
    }

     /**
     * Tests getPieceCount() after one increment.
     */
    @Test
    public void testGetPieceCountAfterIncrement() {
        player.incrementPieceCount();
        assertEquals(1, player.getPieceCount());
    }
}