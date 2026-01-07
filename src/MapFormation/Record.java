package MapFormation;

import java.util.*;

public class Record implements Comparable<Record> {
    private Node node; //station node
    private String line; //Line involved
    private double g; // cost from start
    private double f; // gValue + heuristic
    private Record parent; //came from which state

    public Record(Node node, String line, double g, double f, Record parent) {
        this.node = node;
        this.line = line;
        this.g = g;
        this.f = f;
        this.parent = parent;
    } //assign attributes data provided by algorithm

    /* BASIC GETTERS FOR ENCAPSULATION */
    public Node getNode() {
        return this.node;
    }

    public String getLine() {
        return this.line;
    }

    public double getG() {
        return this.g;
    }

    public Record getParent() {
        return this.parent;
    }

    /* Compare 2 records based on their fScore */
    @Override
    public int compareTo(Record other) {
        return Double.compare(this.f, other.f);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) { //Provided state is itself
            return true;
        }
        if (!(o instanceof Record)) { //Provided state is not instance of state class
            return false;
        }
        Record state = (Record) o; //Convert to state class

        return Objects.equals(node, state.getNode()) &&
               Objects.equals(line, state.getLine()); //check if passed State is same as this by 
               //checking individual attributes that define a state uniquely
    }
}
