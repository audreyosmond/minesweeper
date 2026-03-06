import java.util.*;

public class minesweeper {
    public tile[][] board;
    public int mines;
    private ArrayList<String> revealedCells = new ArrayList<>();

    public minesweeper(int row, int col, int m) {
        board = new tile[row][col];
        mines = m;

        ArrayList<String> mineSpots = new ArrayList<>();
        for (int i = 0; i < mines; ++i) {
            int rowR = (int) (Math.random() * row);
            int colR = (int) (Math.random() * col);
            while (mineSpots.contains(rowR + "" + colR)) {
                rowR = (int) (Math.random() * row);
                colR = (int) (Math.random() * col);
            }
            board[rowR][colR] = new tile(true, -1);
            mineSpots.add(rowR + "" + colR);
        }
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                int num = 0;
                if (!mineSpots.contains(i + "" + j)) {
                    if (mineSpots.contains((i - 1) + "" + (j - 1))) {
                        ++num;
                    }
                    if (mineSpots.contains((i - 1) + "" + (j))) {
                        ++num;
                    }
                    if (mineSpots.contains((i - 1) + "" + (j + 1))) {
                        ++num;
                    }
                    if (mineSpots.contains((i) + "" + (j - 1))) {
                        ++num;
                    }
                    if (mineSpots.contains((i) + "" + (j + 1))) {
                        ++num;
                    }
                    if (mineSpots.contains((i + 1) + "" + (j - 1))) {
                        ++num;
                    }
                    if (mineSpots.contains((i + 1) + "" + (j))) {
                        ++num;
                    }
                    if (mineSpots.contains((i + 1) + "" + (j + 1))) {
                        ++num;
                    }
                    board[i][j] = new tile(false, num);
                }
            }
        }
    }

    public minesweeper(int[][] input) {
        board = new tile[input.length][input[0].length];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[0].length; j++) {
                if (input[i][j] == -1) {
                    tile temp = new tile(true, -1);
                    board[i][j] = temp;
                } else {
                    tile temp = new tile(false, input[i][j]);
                    board[i][j] = temp;
                }
            }
        }
    }

    public int[][] initializeBoard(int rows, int cols, int mineCount) {
        return new int[rows][cols];
    }

    public void reveal0s(int row, int col) {
        revealedCells.add((row) + "" + (col));
        if (row > 0) {
            if (col > 0 && !revealedCells.contains((row - 1) + "" + (col - 1))) {
                revealedCells.add((row - 1) + "" + (col - 1));
                revealCell(row - 1, col - 1);
            }
            if (!revealedCells.contains((row - 1) + "" + (col))) {
                revealedCells.add((row - 1) + "" + (col));
                revealCell(row - 1, col);
            }
            if (col < board[0].length - 1 && !revealedCells.contains((row - 1) + "" + (col + 1))) {
                revealedCells.add((row - 1) + "" + (col + 1));
                revealCell(row - 1, col + 1);
            }
        }
        if (col > 0 && !revealedCells.contains((row) + "" + (col - 1))) {
            revealedCells.add((row) + "" + (col - 1));
            revealCell(row, col - 1);
        }
        if (col < board[0].length - 1 && !revealedCells.contains((row) + "" + (col + 1))) {
            revealedCells.add((row) + "" + (col + 1));
            revealCell(row, col + 1);
        }
        if (row < board.length - 1) {
            if (col > 0 && !revealedCells.contains((row + 1) + "" + (col - 1))) {
                revealedCells.add((row + 1) + "" + (col - 1));
                revealCell(row + 1, col - 1);
            }
            if (!revealedCells.contains((row + 1) + "" + (col))) {
                revealedCells.add((row + 1) + "" + (col));
                revealCell(row + 1, col);
            }

            if (col < board[0].length - 1 && !revealedCells.contains((row + 1) + "" + (col + 1))) {
                revealedCells.add((row + 1) + "" + (col + 1));
                revealCell(row + 1, col + 1);
            }
        }
    }

    public int revealCell(int row, int col) {
        board[row][col].setRevealed(true);
        if (board[row][col].getSurroundingAmount() == 0) {
            reveal0s(row, col);
        }
        return board[row][col].getSurroundingAmount();
    }

    public void flagCell(int row, int col) {
        if (!board[row][col].getFlaggedStatus()) {
            board[row][col].setFlagged(true);
        } else {
            board[row][col].setFlagged(false);
        }
    }

    public int countAdjacentMines(int row, int col) {
        return board[row][col].getSurroundingAmount();
    }

    public boolean checkLoss() {
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (board[i][j].getMineStatus() && board[i][j].getRevealedStatus()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean checkWin() {
        boolean win = false;
        boolean flag = false;
        if (!checkLoss()) {
            for (int i = 0; i < getRows(); ++i) {
                for (int j = 0; j < getCols(); ++j) {
                    if (board[i][j].getRevealedStatus() && !board[i][j].getMineStatus()) {
                        win = true;
                        flag = true;
                    }
                    if (board[i][j].getMineStatus() && !board[i][j].getRevealedStatus()) {
                        win = true;
                        flag = true;
                    }
                    if (!flag) {
                        return false;
                    }
                }
            }
            
            flag=false;
            for (int i = 0; i < getRows(); ++i) {
                for (int j = 0; j < getCols(); ++j) {
                    if (board[i][j].getMineStatus() && board[i][j].getFlaggedStatus()) {
                        flag = true;
                    }
                    if(!board[i][j].getMineStatus()&&!board[i][j].getFlaggedStatus()){
                        flag= true;
                    }
                    if(!board[i][j].getMineStatus()&&board[i][j].getFlaggedStatus()){
                        flag=false;
                        break;
                    }
                    if(board[i][j].getMineStatus()&&!board[i][j].getFlaggedStatus()){
                        flag=false;
                        break;
                    }
                }
            }
        }
        return flag;
    }

    public int getRows() {
        return board.length;
    }

    public int getCols() {
        return board[0].length;
    }

    public int getTotalMines() {
        int cnt = 0;
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (board[i][j].getMineStatus()) {
                    ++cnt;
                }
            }
        }
        return cnt;
    }

    public String toString() {
        String str = "    ";
        for (int i = 0; i < board[0].length; ++i) {
            str += (i + 1) + " ";
        }
        str += "\n";
        str += "\n";
        for (int i = 0; i < board.length; i++) {
            str += (i + 1) + "  ";
            if (i < 9) {
                str += " ";
            }
            for (int j = 0; j < board[0].length; j++) {
                str += board[i][j].toString() + " ";
            }
            str += "\n";
        }
        return str;
    }

    public tile getCell(int row, int col) {
        return board[row][col];
    }
}