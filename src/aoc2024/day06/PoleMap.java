package aoc2024.day06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PoleMap {
    List<List<Character>> map;

    int x = 0;
    int y = 0;

    Direction direction = Direction.NORTH;

    int visited = 1;

    int loops = 0;

    public boolean move() {
        Character next = next();

        //printMap();

        if (next == null) {
            return false;
        }

        if (next == '#') {
            turn();
            return true;
        }

        if (isLoopEligible()) {
            loops++;
        }

        switch (direction) {
            case NORTH -> {
                if (next == '.') {
                    updateChar(x, y - 1);
                    visited++;
                }
                y--;
                return true;
            }
            case EAST -> {
                if (next == '.') {
                    updateChar(x + 1, y);
                    visited++;
                }
                x++;
                return true;
            }
            case SOUTH -> {
                if (next == '.') {
                    updateChar(x, y + 1);
                    visited++;
                }
                y++;
                return true;
            }
            case WEST -> {
                if (next == '.') {
                    updateChar(x - 1, y);
                    visited++;
                }
                x--;
                return true;
            }
        }

        return true;
    }

    public void turn() {
        direction = nextDir();
    }

    public Direction nextDir() {
        return nextDir(direction);
    }

    public Direction nextDir(Direction dir) {
        switch (dir) {
            case NORTH -> {
                return Direction.EAST;
            }
            case EAST -> {
                return Direction.SOUTH;
            }
            case SOUTH -> {
                return Direction.WEST;
            }
            case WEST -> {
                return Direction.NORTH;
            }
        }

        return null;
    }

    public Character next() {
        switch (direction) {
            case NORTH -> {
                return get(x, y - 1);
            }
            case EAST -> {
                return get(x + 1, y);
            }
            case SOUTH -> {
                return get(x, y + 1);
            }
            case WEST -> {
                return get(x - 1, y);
            }
        }

        return null;
    }

    public Character get(int x, int y) {
        if (x < 0 || y < 0 || x >= map.getFirst().size() || y >= map.size()) {
            return null;
        }

        return map.get(y).get(x);
    }

    public void updateChar(int x, int y) {
        List<Character> line = map.get(y);
        //line.set(x, 'X');
        map.set(y, line);
    }

    public void printMap(List<List<Character>> map) {
        for (int i = 0; i < map.size(); i++) {
            List<Character> line = map.get(i);

            for (int j = 0; j < line.size(); j++) {
                Character cell = line.get(j);

                if (j == x && i == y) {
                    switch (direction) {
                        case NORTH -> System.out.print('^');
                        case EAST -> System.out.print('>');
                        case SOUTH -> System.out.print('V');
                        case WEST -> System.out.print('<');
                    }
                } else {
                    System.out.print(cell);
                }
            }
            System.out.println();
        }
        System.out.println();
    }


    public boolean isLoopEligible() {

        List<List<Character>> copy = createCopy(map);
        List<Character> values;
        switch (direction) {
            case NORTH -> {
                values = copy.get(y - 1);
                values.set(x, '#');
                copy.set(y - 1, values);
            }
            case EAST -> {
                values = copy.get(y);
                values.set(x + 1, '#');
                copy.set(y, values);
            }
            case SOUTH -> {
                values = copy.get(y + 1);
                values.set(x, '#');
                copy.set(y + 1, values);
            }
            case WEST -> {
                values = copy.get(y);
                values.set(x - 1, '#');
                copy.set(y, values);
            }
        }

        //System.out.println("Loop detection going " + direction + " from x: " + x + " / y: " + y);
        //printMap(map);
        //printMap(copy);

        LineCheck line = hasObstacle(nextDir(), x, y, copy);
        if (line == null) {
            return false;
        }

        int checkPointX = -1;
        int checkPointY = -1;
        Direction checkPointDirection = direction;
        int i = 0;
        boolean ok = true;
        while (ok) {
            line = hasObstacle(line, copy);
            if (line == null) {
                //printMap(copy);
                return false;
            }

            if ((line.direction == direction || line.direction == nextDir(direction)) && line.x == x && line.y == y) {
                //&& (((direction == Direction.NORTH || direction == Direction.SOUTH) && line.x == x)
                //    || (direction == Direction.WEST || direction == Direction.EAST) && line.y == y)) {
                printMap(copy);
                return true;
            }

            if (line.x == checkPointX && line.y == checkPointY && checkPointDirection == line.direction) {
                printMap(copy);
                return true;
            }

            if (i == 200) {
                checkPointX = line.x;
                checkPointY = line.y;
                checkPointDirection = line.direction;
            }

            i++;
        }

        return false;
    }

    public LineCheck hasObstacle(LineCheck line, List<List<Character>> map) {
        return hasObstacle(line.direction, line.x, line.y, map);
    }

    public LineCheck hasObstacle(Direction dir, int xPos, int yPos, List<List<Character>> map) {
        switch (dir) {
            case NORTH -> {
                for (int i = yPos - 1; i >= 0; i--) {
                    if (map.get(i).get(xPos) == '#') {
                        List<Character> values = map.get(i + 1);
                        values.set(xPos, '+');
                        map.set(i + 1, values);
                        return new LineCheck(xPos, i + 1, nextDir(dir));
                    } else {
                        List<Character> values = map.get(i);
                        values.set(xPos, '|');
                        map.set(i, values);
                    }
                }
            }
            case EAST -> {
                for (int i = xPos + 1; i < map.getFirst().size(); i++) {
                    if (map.get(yPos).get(i) == '#') {
                        List<Character> values = map.get(yPos);
                        values.set(i - 1, '+');
                        map.set(yPos, values);
                        return new LineCheck(i - 1, yPos, nextDir(dir));
                    } else {
                        List<Character> values = map.get(yPos);
                        values.set(i, '-');
                        map.set(yPos, values);
                    }
                }
            }
            case SOUTH -> {
                for (int i = yPos + 1; i < map.size(); i++) {
                    if (map.get(i).get(xPos) == '#') {
                        List<Character> values = map.get(i - 1);
                        values.set(xPos, '+');
                        map.set(i - 1, values);
                        return new LineCheck(xPos, i - 1, nextDir(dir));
                    } else {
                        List<Character> values = map.get(i);
                        values.set(xPos, '|');
                        map.set(i, values);
                    }
                }
            }
            case WEST -> {
                for (int i = xPos - 1; i >= 0; i--) {
                    if (map.get(yPos).get(i) == '#') {
                        List<Character> values = map.get(yPos);
                        values.set(i + 1, '+');
                        map.set(yPos, values);
                        return new LineCheck(i + 1, yPos, nextDir(dir));
                    } else {
                        List<Character> values = map.get(yPos);
                        values.set(i, '-');
                        map.set(yPos, values);
                    }
                }
            }
        }
        return null;
    }

    public List<List<Character>> createCopy(List<List<Character>> src) {
        List<List<Character>> dest = new ArrayList<>();
        for (List<Character> line : src) {
            List<Character> newLine = new ArrayList<>();

            for (Character c : line) {
                newLine.add(Character.valueOf(c));
            }

            dest.add(newLine);
        }

        return dest;
    }
}
