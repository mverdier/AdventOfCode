package aoc2023.day12;

import java.util.ArrayList;
import java.util.List;

public class Row {

    private String springs;

    private List<Integer> groups = new ArrayList<>();

    public String getSprings() {
        return springs;
    }

    public void setSprings(String springs) {
        this.springs = springs;
    }

    public List<Integer> getGroups() {
        return groups;
    }

    public void setGroups(List<Integer> groups) {
        this.groups = groups;
    }

    public void addGroup(Integer group) {
        if (this.groups == null) {
            this.groups = new ArrayList<>();
        }

        this.groups.add(group);
    }
}
