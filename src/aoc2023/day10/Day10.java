package aoc2023.day10;

import java.io.*;
import java.util.*;

public class Day10 {

    public static Integer process() {
        Date start = new Date();

        List<String> pipes = input();

        if (pipes == null) {
            return null;
        }

        List<Tile> southList = new ArrayList<>();
        List<Tile> northList = new ArrayList<>();
        Tile startTile = new Tile();

        for (int i = 0; i < pipes.size(); i++) {
            String line = pipes.get(i);
            if (line.contains("S")) {
                startTile = new Tile(line.indexOf('S'), i, 'S');
            }
        }

        Tile pNorth = startTile.copy();
        Tile pSouth = startTile.copy();
        List<Tile> tiles = findStartingTiles(startTile, pipes);
        Tile north = tiles.get(0);
        Tile south = tiles.get(1);
        northList.add(north);
        southList.add(south);

        boolean done = false;
        while (!done) {

            Tile nNorth = getNextTile(north, pNorth, pipes);
            northList.add(nNorth);
            pNorth = north;
            north = nNorth;

            Tile nSouth = getNextTile(south, pSouth, pipes);
            southList.add(nSouth);
            pSouth = south;
            south = nSouth;

            if (north.getX() == south.getX() && north.getY() == south.getY()) {
                done = true;
            }
        }


        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        printMap(startTile, northList, southList);

        return northList.size();
    }

    private static List<Tile> findStartingTiles(Tile start, List<String> pipes) {
        Tile north = null;
        Tile south = null;

        Tile tile;

        //North
        tile = getTile(start.getX(), start.getY() - 1, pipes);
        if (tile != null && (tile.getVal() == 'F' || tile.getVal() == '7' || tile.getVal() == '|')) {
            if (north == null) {
                north = tile.copy();
            } else if (south == null) {
                south = tile.copy();
            }
        }

        //South
        tile = getTile(start.getX(), start.getY() + 1, pipes);
        if (tile != null && (tile.getVal() == 'L' || tile.getVal() == 'J' || tile.getVal() == '|')) {
            if (north == null) {
                north = tile.copy();
            } else if (south == null) {
                south = tile.copy();
            }
        }

        //West
        tile = getTile(start.getX() - 1, start.getY(), pipes);
        if (tile != null && (tile.getVal() == 'F' || tile.getVal() == 'L' || tile.getVal() == '-')) {
            if (north == null) {
                north = tile.copy();
            } else if (south == null) {
                south = tile.copy();
            }
        }

        //East
        tile = getTile(start.getX() + 1, start.getY(), pipes);
        if (tile != null && (tile.getVal() == 'J' || tile.getVal() == '7' || tile.getVal() == '-')) {
            if (north == null) {
                north = tile.copy();
            } else if (south == null) {
                south = tile.copy();
            }
        }

        return Arrays.asList(north, south);
    }

    private static Tile getTile(int x, int y, List<String> pipes) {
        if (y < 0 || y >= pipes.size()
            || x < 0 || x >= pipes.get(y).length()) {
            return null;
        }
        return new Tile(x, y, pipes.get(y).charAt(x));
    }

   private static Tile getNextTile(Tile current, Tile previous, List<String> pipes) {
        int x;
        int y;

        switch (current.getVal()) {
            case '-':
                if (previous.getX() > current.getX()) {
                    x = previous.getX() - 2;
                } else {
                    x = previous.getX() + 2;
                }

                return getTile(x, current.getY(), pipes);
            case '|':
                if (previous.getY() > current.getY()) {
                    y = previous.getY() - 2;
                } else {
                    y = previous.getY() + 2;
                }

                return getTile(current.getX(), y, pipes);
            case 'L':
                if (previous.getX() == current.getX()) {
                    x = previous.getX() + 1;
                    y = previous.getY() + 1;
                } else {
                    x = previous.getX() - 1;
                    y = previous.getY() - 1;
                }

                return getTile(x, y, pipes);
            case '7':
                if (previous.getX() == current.getX()) {
                    x = previous.getX() - 1;
                    y = previous.getY() - 1;
                } else {
                    x = previous.getX() + 1;
                    y = previous.getY() + 1;
                }

                return getTile(x, y, pipes);
            case 'F':
                if (previous.getX() == current.getX()) {
                    x = previous.getX() + 1;
                    y = previous.getY() - 1;
                } else {
                    x = previous.getX() - 1;
                    y = previous.getY() + 1;
                }

                return getTile(x, y, pipes);
            case 'J':
                if (previous.getX() >= current.getX()) {
                    x = previous.getX() - 1;
                    y = previous.getY() + 1;
                } else {
                    x = previous.getX() + 1;
                    y = previous.getY() - 1;
                }

                return getTile(x, y, pipes);
            case '.':
                System.out.println(".");
                break;
            case 'S':
                System.out.println("S");
                break;
            default:
                System.out.println("Unknown character " + current.getVal());
        }

        return null;
    }

    private static List<String> input() {
        FileInputStream stream;
        try {
            stream = new FileInputStream("src/aoc2023.resources/day10_input.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }


        List<String> pipes = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));

        String strLine;
        try {
            while ((strLine = reader.readLine()) != null) {
                pipes.add(strLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return pipes;
    }

    public static int printMap(Tile start, List<Tile> list1, List<Tile> list2) {
        Map<Integer, Map<Integer, Character>> map = new HashMap<>();

        int insideTiles = 0;
        Map<Integer, Character> startLine = new HashMap<>();
        startLine.put(start.getX(), start.getVal());
        map.put(start.getY(), startLine);
        int highestY = start.getY();
        for (Tile tile : list1) {
            Map<Integer, Character> line = map.get(tile.getY());

            if (line == null) {
                line = new HashMap<>();
            }
            line.put(tile.getX(), tile.getVal());
            map.put(tile.getY(), line);

            if (tile.getY() > highestY) {
                highestY = tile.getY();
            }
        }

        for (Tile tile : list2) {
            Map<Integer, Character> line = map.get(tile.getY());

            if (line == null) {
                line = new HashMap<>();
            }
            line.put(tile.getX(), tile.getVal());
            map.put(tile.getY(), line);

            if (tile.getY() > highestY) {
                highestY = tile.getY();
            }
        }

        for (int y = 0; y <= highestY; y++) {
            Map<Integer, Character> line = map.get(y);

            if (line == null || line.isEmpty()) {
                continue;
            }

            Integer upIndex = null;
            int highestX = Collections.max(line.entrySet(), Map.Entry.comparingByKey()).getKey();
            for (int x = 0; x <= highestX; x++) {
                Character character = line.get(x);

                if (character == null) {
                    System.out.print(" ");
                    if (upIndex != null) {
                        insideTiles++;
                    }

                } else if (character == '-') {
                    System.out.print("─");

                } else if (character == '|') {
                    if (upIndex == null) {
                        upIndex = x;
                    } else {
                        upIndex = null;
                    }

                    System.out.print("│");

                } else if (character == 'F') {
                    if (upIndex == null) {
                        upIndex = x;
                    } else {
                        upIndex = null;
                    }

                    System.out.print("┌");

                } else if (character == '7') {
                    if (upIndex == null) {
                        upIndex = x;
                    } else {
                        upIndex = null;
                    }

                    System.out.print("┐");

                } else if (character == 'L') {
                    System.out.print("└");

                } else if (character == 'J') {
                    System.out.print("┘");

                } else if (character == 'S') {
                    if (upIndex == null) {
                        upIndex = x;
                    } else {
                        insideTiles += (x - upIndex - 1);
                        upIndex = null;
                    }

                    System.out.print("S");
                }
            }

            System.out.println();
        }

        return insideTiles;
    }






    public static Integer process2() {
        Date start = new Date();

        List<String> pipes = input();

        if (pipes == null) {
            return null;
        }

        List<Tile> southList = new ArrayList<>();
        List<Tile> northList = new ArrayList<>();
        Tile startTile = new Tile();

        for (int i = 0; i < pipes.size(); i++) {
            String line = pipes.get(i);
            if (line.contains("S")) {
                startTile = new Tile(line.indexOf('S'), i, 'S');
            }
        }

        Tile pNorth = startTile.copy();
        Tile pSouth = startTile.copy();
        List<Tile> tiles = findStartingTiles(startTile, pipes);
        Tile north = tiles.get(0);
        Tile south = tiles.get(1);
        northList.add(north);
        southList.add(south);

        boolean done = false;
        while (!done) {

            Tile nNorth = getNextTile(north, pNorth, pipes);
            northList.add(nNorth);
            pNorth = north;
            north = nNorth;

            Tile nSouth = getNextTile(south, pSouth, pipes);
            southList.add(nSouth);
            pSouth = south;
            south = nSouth;

            if (nNorth.getX() == startTile.getX() && nNorth.getY() == startTile.getY()) {
                System.out.println();
            }

            if (north.getX() == south.getX() && north.getY() == south.getY()) {
                done = true;
            }
        }

        Date end = new Date();

        System.out.println("Execution time " + (end.getTime() - start.getTime()));

        return printMap(startTile, northList, southList);
    }
}
