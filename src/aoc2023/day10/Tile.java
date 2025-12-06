package aoc2023.day10;

public class Tile {
    private int x;

    private int y;

    private char val;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public char getVal() {
        return val;
    }

    public void setVal(char val) {
        this.val = val;
    }

    public Tile(int x, int y, char val) {
        this.x = x;
        this.y = y;
        this.val = val;
    }

    public Tile() {
    }

    public Tile copy() {
        return new Tile(this.x, this.y, this.val);
    }
}
