import java.io.*;
import java.util.*;

public class minesweepermain {
    public static void main(String[] args) throws IOException {
        Scanner boardInput = new Scanner(new File("./src/minesweepExample.txt"));
        int[][] arr = new int[boardInput.nextInt()][boardInput.nextInt()];
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 6; ++j) {
                arr[i][j] = boardInput.nextInt();
            }
        }
        //minesweeper game = new minesweeper(arr);
        minesweeper game = new minesweeper(10, 10, 20);

        Scanner userInput = new Scanner(System.in);
        while (!game.checkLoss() && !game.checkWin()) {
            System.out.print(game.toString());
            System.out.println();
            System.out.println("\"flag\" or \"reveal\" row# col#");
            String move = userInput.next();
            String row1 = userInput.next();
            String col1 = userInput.next();
            try {
                int col = 0;
                int row = Integer.parseInt(row1);
                try {
                    col = Integer.parseInt(col1);
                    if (row < 0 || row > game.getRows() || col < 0 || col > game.getCols()) {
                        System.out.println("Invalid input");
                    } else {
                        if (move.equals("reveal")||move.equals("r")) {
                            game.revealCell(row - 1, col - 1);
                        } else if (move.equals("flag")||move.equals("f")) {
                            game.flagCell(row - 1, col - 1);
                        } else {
                            System.out.println("Invalid input");
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }

            if (game.checkLoss()) {
                System.out.print(game.toString());
                System.out.println("You lose");
            }
            if (game.checkWin()) {
                System.out.print(game.toString());
                System.out.println("You win");
            }
        }
    }
}