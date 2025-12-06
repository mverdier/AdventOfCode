package aoc2023.day02;

public class Pick {
    int red;
    int blue;
    int green;

    public int getBlue() {
        return blue;
    }

    public int getGreen() {
        return green;
    }

    public int getRed() {
        return red;
    }

    public void setBlue(int blue) {
        this.blue = blue;
    }

    public void setRed(int red) {
        this.red = red;
    }

    public void setGreen(int green) {
        this.green = green;
    }

    public boolean anyGreaterThanMax(int maxBlue, int maxGreen, int maxRed) {
        return getBlue() > maxBlue || getRed() > maxRed || getGreen() > maxGreen;
    }

    @Override
    public String toString() {
        return "Green " + getGreen() + " / Blue " + getBlue() + " / Red " + getRed();
    }

    public long getPower() {
        return red * green * blue;
    }
}
