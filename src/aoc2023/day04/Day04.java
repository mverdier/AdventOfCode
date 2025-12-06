package aoc2023.day04;

import java.io.*;
import java.util.*;

public class Day04 {

    public static Integer process() {
        Date start = new Date();

        Map<Integer, Scratchcard> cards = cards();

        if (cards == null) {
            return null;
        }

        int total = 0;

        for (Map.Entry<Integer, Scratchcard> entry : cards.entrySet()) {
            int points = 0;

            for (Integer winner : entry.getValue().getWinningNumbers()) {
                if (entry.getValue().getOwnedNumbers().contains(winner)) {
                    if (points == 0) {
                        points = 1;
                    } else {
                        points *= 2;
                    }
                }
            }

            total += points;
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    public static Long process2() {
        Date start = new Date();

        Map<Integer, Scratchcard> cards = cards();

        if (cards == null) {
            return null;
        }

        long total = 0;

        for (int i = 1; i < cards.size() + 1; i++) {

            Scratchcard card = cards.get(i);
            if (card == null) {
                continue;
            }

            int copies = 0;

            for (Integer winner : card.getWinningNumbers()) {
                if (card.getOwnedNumbers().contains(winner)) {
                    copies++;
                }
            }

            for (int j = 0; j < copies; j++) {
                Scratchcard otherCard = cards.get(j + i + 1);

                if (otherCard != null) {
                    otherCard.incrementDuplicates(card.getDuplicates());
                    cards.put(j + i + 1, otherCard);
                }
            }
        }

        for (int i = 1; i < cards.size() + 1; i++) {
            Scratchcard card = cards.get(i);
            if (card != null) {
                total += card.getDuplicates();
            }
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }

    private static Map<Integer, Scratchcard> cards() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day04_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        Map<Integer, Scratchcard> output = new HashMap<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                Scratchcard card = new Scratchcard();

                String[] strings = strLine.split(":");
                String[] numbers = strings[1].split("\\|");

                String[] winningNumbers = numbers[0].split(" ");
                for (String value : winningNumbers) {
                    if (value != "") {
                        card.addWinningNumber(Integer.parseInt(value));
                    }
                }

                String[] ownedNumbers = numbers[1].split(" ");
                for (String value : ownedNumbers) {
                    if (value != "") {
                        card.addOwnedNumber(Integer.parseInt(value));
                    }
                }

                int cardNumber = Integer.parseInt(strings[0].replaceAll("[^0-9]", ""));
                card.setCardNumber(cardNumber);

                output.put(cardNumber, card);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return output;
    }
}
