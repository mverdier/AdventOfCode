package aoc2023.day07;

import java.io.*;
import java.util.*;

public class Day07 {

    public static Long process() {
        Date start = new Date();

        List<Hand> hands = hands();

        if (hands == null) {
            return null;
        }

        long winnings = calculateWinnings(hands);


        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return winnings;
    }

    private static long calculateWinnings(List<Hand> hands) {
        List<Hand> fives = new ArrayList<>();
        List<Hand> fours = new ArrayList<>();
        List<Hand> fulls = new ArrayList<>();
        List<Hand> threes = new ArrayList<>();
        List<Hand> twoPairs = new ArrayList<>();
        List<Hand> onePair = new ArrayList<>();
        List<Hand> highs = new ArrayList<>();

        for (Hand hand : hands) {
            String cards = hand.getHand();

            Map<Character, Integer> map = new HashMap<>();

            for (int i = 0; i < cards.length(); i++) {
                Integer currentCount = map.get(cards.charAt(i));

                if (currentCount == null) {
                    currentCount = 0;
                }

                map.put(cards.charAt(i), currentCount + 1);
            }

            fillLists(fives, fours, fulls, threes, twoPairs, onePair, highs, map, hand);
        }

        Collections.sort(fives);
        Collections.sort(fours);
        Collections.sort(fulls);
        Collections.sort(threes);
        Collections.sort(twoPairs);
        Collections.sort(onePair);
        Collections.sort(highs);

        List<List<Hand>> lists = Arrays.asList(highs, onePair, twoPairs,  threes, fulls, fours, fives);

        long total = 0L;
        long index = 1;

        for (List<Hand> list : lists) {
            for (Hand hand : list) {
                total += hand.getBid() * index;
                index++;
            }
        }

        return total;
    }

    private static void fillLists(List<Hand> fives,
                                  List<Hand> fours,
                                  List<Hand> fulls,
                                  List<Hand> threes,
                                  List<Hand> twoPairs,
                                  List<Hand> onePair,
                                  List<Hand> highs,
                                  Map<Character, Integer> map,
                                  Hand hand) {
        boolean alreadyOnePair = false;
        boolean alreadyOneTriple = false;
        Integer jcount = map.get('J');

        if (jcount == null) {
            jcount = 0;
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getKey() == 'J') {
                if (jcount >= 4) {
                    System.out.println(hand.getHand() + " fives");
                    fives.add(hand);
                    return;
                }
                continue;
            }

            if (entry.getValue() == 5) {
                fives.add(hand);
                System.out.println(hand.getHand() + " fives");
                return;
            }

            if (entry.getValue() == 4) {
                if (jcount == 1) {
                    fives.add(hand);
                    System.out.println(hand.getHand() + " fives");
                    return;
                }
                System.out.println(hand.getHand() + " fours");
                fours.add(hand);
                return;
            }

            if (entry.getValue() == 3) {
                if (jcount == 2) {
                    fives.add(hand);
                    System.out.println(hand.getHand() + " fives");
                    return;
                } else if (jcount == 1) {
                    System.out.println(hand.getHand() + " fours");
                    fours.add(hand);
                    return;
                }

                if (alreadyOnePair) {
                    System.out.println(hand.getHand() + " fulls");
                    fulls.add(hand);
                    return;
                } else {
                    alreadyOneTriple = true;
                    continue;
                }
            }

            if (entry.getValue() == 2) {
                if (alreadyOnePair) {
                    if (jcount == 1) {
                        System.out.println(hand.getHand() + " fulls");
                        fulls.add(hand);
                        return;
                    }
                    System.out.println(hand.getHand() + " two pairs");
                    twoPairs.add(hand);
                    return;
                } else if (alreadyOneTriple) {
                    System.out.println(hand.getHand() + " fulls");
                    fulls.add(hand);
                    return;
                } else {
                    alreadyOnePair = true;
                }
            }
        }

        if (alreadyOneTriple) {
            threes.add(hand);
            System.out.println(hand.getHand() + " threes");
        } else if (alreadyOnePair) {
            if (jcount == 1) {
                threes.add(hand);
                System.out.println(hand.getHand() + " threes");
                return;
            }

            if (jcount == 2) {
                fours.add(hand);
                System.out.println(hand.getHand() + " fours");
                return;
            }

            if (jcount == 3) {
                fives.add(hand);
                System.out.println(hand.getHand() + " fives");
                return;
            }

            System.out.println(hand.getHand() + " one pair");
            onePair.add(hand);
        } else {
            if (jcount == 1) {
                onePair.add(hand);
                System.out.println(hand.getHand() + " one pair");
                return;
            }

            if (jcount == 2) {
                threes.add(hand);
                System.out.println(hand.getHand() + " threes");
                return;
            }

            if (jcount == 3) {
                fours.add(hand);
                System.out.println(hand.getHand() + " fours");
                return;
            }

            System.out.println(hand.getHand() + " highs");
            highs.add(hand);
        }
    }

    private static List<Hand> hands() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day07_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        List<Hand> hands = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {

                String[] strings = strLine.split(" ");

                Hand hand = new Hand();
                hand.setHand(strings[0]);
                hand.setBid(Long.parseLong(strings[1]));

                hands.add(hand);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return hands;
    }





    public static Long process2() {
        Date start = new Date();

        List<Hand> hands = hands();

        long total = 0L;

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return total;
    }
}
