package aoc2023.day04;

import java.util.HashSet;
import java.util.Set;

public class Scratchcard {

    Set<Integer> winningNumbers;

    Set<Integer> ownedNumbers;

    int duplicates = 1;

    int cardNumber;

    public Set<Integer> getWinningNumbers() {
        return winningNumbers;
    }

    public void setWinningNumbers(Set<Integer> winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    public Set<Integer> getOwnedNumbers() {
        return ownedNumbers;
    }

    public void setOwnedNumbers(Set<Integer> ownedNumbers) {
        this.ownedNumbers = ownedNumbers;
    }

    public int getDuplicates() {
        return duplicates;
    }

    public void setDuplicates(int duplicates) {
        this.duplicates = duplicates;
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void incrementDuplicates() {
        this.incrementDuplicates(1);
    }


    public void incrementDuplicates(int increment) {
        this.duplicates += increment;
    }

    public void addOwnedNumber(Integer ownedNumber) {
        if (this.ownedNumbers == null) {
            this.ownedNumbers = new HashSet<>();
        }

        this.ownedNumbers.add(ownedNumber);
    }

    public void addWinningNumber(Integer winningNumber) {
        if (this.winningNumbers == null) {
            this.winningNumbers = new HashSet<>();
        }

        this.winningNumbers.add(winningNumber);
    }
}
