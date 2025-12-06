package aoc2023.day09;

import java.util.ArrayList;
import java.util.List;

public class History {
    private List<Integer> numbers = new ArrayList<>();

    public List<Integer> getNumbers() {
        return numbers;
    }

    public void setNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public void addNumber(Integer number) {
        this.numbers.add(number);
    }
}
