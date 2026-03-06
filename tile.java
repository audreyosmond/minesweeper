public class tile {
    private boolean isMine = false;
    private int surround;
    private boolean isFlagged = false;
    private boolean revealed = false;
    private String chr = "#";

    public tile(boolean mine, int surrounding) {
        isMine = mine;
        surround = surrounding;
    }

    public void setSurrounding(int amount) {
        surround = amount;
    }

    public void setFlagged(boolean flag) {
        if (!revealed) {
            isFlagged = flag;
            if (flag) {
                chr = "F";
            } else {
                chr = "#";
            }
        }
    }

    public void setRevealed(boolean reveal) {
        revealed = reveal;
        if (reveal) {
            chr = "" + surround;
        } else {
            chr = "#";
        }
    }

    public boolean getMineStatus() {
        return isMine;
    }

    public boolean getFlaggedStatus() {
        return isFlagged;
    }

    public int getSurroundingAmount() {
        return surround;
    }

    public boolean getRevealedStatus() {
        return revealed;
    }

    public String toString() {
        return chr;
    }
}