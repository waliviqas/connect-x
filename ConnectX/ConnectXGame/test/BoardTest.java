import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests Board class
 * @author Steven Saleeb
 * @author Mina Abdel-Masih
 * @author Andrew Myrick
 * @author Wali Viqas
 */

public class BoardTest {
    private Board board;
    private Board board2;


    @BeforeEach
    public void setUp() {
        board = new Board(8, 8, 4);
    }
    @BeforeEach
    public void setUp2() {
        board2 = new Board(6, 6, 3);
    }
    @Test
    public void testGetRows() {
        assertEquals(8, board.getRows(), "Test getRows");
    }

    @Test
    public void testGetRows2() {
        assertEquals(6, board2.getRows(), "Test getRows");
    }

    @Test
    public void testGetCols() {
        assertEquals(8, board.getCols(), "Test getCols");
        
    }

    @Test
    public void testGetCols2() {
        assertEquals(6, board2.getCols(), "Test getCols");
        
    }

    @Test
    public void testGetMaxConnected() {
        assertEquals(4, board.getMaxConnected(), "Test getMaxConnected");
        
    }

    @Test
    public void testGetMaxConnected2() {
        assertEquals(3, board2.getMaxConnected(), "Test getMaxConnected");
        
    }

    @Test
    public void testGetGrid() {
        char[][] charBoard = this.board.getGrid();
        char [][] testBoard = board.getGrid();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertEquals(charBoard[i][j], testBoard[i][j], "Test grid");
            }
        }
    }

    
    

            
}