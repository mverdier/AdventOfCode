package aoc2023.day08;

import util.Pair;

import java.util.HashMap;
import java.util.Map;

public class Directions {
    private String directions;

    private Map<String, Pair<String, String>> indications;

    public String getDirections() {
        return directions;
    }

    public void setDirections(String directions) {
        this.directions = directions;
    }

    public Map<String, Pair<String, String>> getIndications() {
        return indications;
    }

    public void setIndications(Map<String, Pair<String, String>> indications) {
        this.indications = indications;
    }

    public void addIndications(String input, Pair<String, String> pair) {
        if (this.indications == null) {
            this.indications = new HashMap<>();
        }

        this.indications.put(input, pair);
    }
}
