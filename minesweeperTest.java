import static org.junit.Assert.*;

import java.util.Scanner;
import java.io.File;
import org.junit.*;

public class minesweeperTest {

    private minesweeper ms;

    @Before
    public void setUp() {
        try {
            Scanner s = new Scanner(new File("./src/minesweepExample.txt"));
            int rows = s.nextInt();
            int cols = s.nextInt();
            int[][] board = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    board[i][j] = s.nextInt();
                }
            }
            ms = new minesweeper(board);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Test
    public void testBoardLength() {
        assertEquals("Test Board Length is 6", ms.getRows(), 6);
    }

    @Test
    public void testBoardWidth(){
        assertEquals("Test Board Width is 6", ms.getCols(), 6);
    }

    @Test
    public void testNumMines(){
        assertEquals("Numbers of mines is 4",ms.getTotalMines(),4);
    }

    @Test
    public void testMinesValid(){
        assertEquals("Empty tile 3 1 should have 0 adjacent mines",ms.countAdjacentMines(3,1),0);
    }

    @Test
    public void testRevealEmptyCell(){
        assertEquals("Reveal empty cell 3 1 should return 0",ms.revealCell(3, 1),0);
    }

    @Test
    public void testRevealNonEmptyCell(){
        assertEquals("Reveal cell with adjacent mines 1 2 should return 2",ms.revealCell(1, 2),2);
    }

    @Test
    public void testRevealMine(){
        assertEquals("Reveal mine at 1 1 should return -1",ms.revealCell(1,1),-1);

    }

    @Test
    public void testRevealRevealedCell(){
        ms.revealCell(3,4);
        assertEquals("Reveal cell 3 4 twice should return 2",ms.revealCell(3,4),2);
    }

    @Test
    public void testRevealFlagged(){
        ms.flagCell(1,2);
        assertEquals("Reveal flagged cell 1 2 should return 2",ms.revealCell(1, 2),2);
    }

    @Test
    public void testFlagUnrevealed(){
        ms.flagCell(0,1);
        assertTrue("cell 0 1 should be flagged",ms.getCell(0,1).getFlaggedStatus());
    }

    @Test
    public void testUnflag(){
        ms.flagCell(2,5);
        ms.flagCell(2,5);
        assertFalse("cell 2 5 should be unflagged",ms.getCell(2,5).getFlaggedStatus());
    }

    @Test
    public void testMineCountCornerCell(){
        assertEquals("cell 0 0 should have one adjacent mine",ms.countAdjacentMines(0, 0),1);
    }

    @Test
    public void testMineCountEdgeCell(){
        assertEquals("cell 1 5 should have one adjacent mine",ms.countAdjacentMines(1, 5),1);
    }

    @Test
    public void testMineCountCenterCell(){
        assertEquals("cell 2 2 should have 2 adjacent mines",ms.countAdjacentMines(2, 2),2);
    }

    @Test
    public void testMineCountNoMines(){
        assertEquals("cell 4 4 should have no adjacent mines",ms.countAdjacentMines(4, 4),0);
    }

    @Test
    public void testRevealMineTriggersLoss(){
        ms.revealCell(2, 3);
        assertTrue("Reveal mine 2 3 should trigger loss",ms.checkLoss());
    }

    @Test
    public void testWin(){
        for(int i=0;i<ms.getRows();++i){
            for(int j=0;j<ms.getCols();++j){
                if(!ms.getCell(i, j).getMineStatus()){
                    ms.revealCell(i, j);
                }
            }
        }
        assertTrue("Revealing all non-mine cells should trigger win",ms.checkWin());
    }
}