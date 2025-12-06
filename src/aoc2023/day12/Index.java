package aoc2023.day12;

public class Index {

    private int index;

    private boolean state; //false = '.', true = '#'

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public Index(int index, boolean state) {
        this.index = index;
        this.state = state;
    }
}
