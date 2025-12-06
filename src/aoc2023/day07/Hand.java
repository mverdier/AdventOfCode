package aoc2023.day07;

public class Hand implements Comparable<Hand> {

    private String hand;

    private long bid;

    public String getHand() {
        return hand;
    }

    public void setHand(String hand) {
        this.hand = hand;
    }

    public long getBid() {
        return bid;
    }

    public void setBid(long bid) {
        this.bid = bid;
    }

    @Override
    public int compareTo(Hand o) {

        for (int i = 0; i < this.hand.length(); i++) {
            if (this.hand.charAt(i) == o.hand.charAt(i)) {
                continue;
            }

            int compareVals = Integer.compare(getVal(this.hand.charAt(i)), getVal(o.hand.charAt(i)));
            if (compareVals != 0) {
                return compareVals;
            }
        }

        return 0;
    }

    int getVal(char c) {
        if (Character.isDigit(c)) {
            return Integer.parseInt("" + c);
        }

        if (c == 'T') {
            return 10;
        }

        if (c == 'J') {
            return 1;
        }

        if (c == 'Q') {
            return 12;
        }

        if (c == 'K') {
            return 13;
        }

        if (c == 'A') {
            return 14;
        }

        System.out.println("Unhandled? " + c);
        return 0;
    }
}
