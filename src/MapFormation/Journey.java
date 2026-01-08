package MapFormation;

import java.util.List;

/* Basic struct class which hold information and has getters along with equals and toString method */
public class Journey {
    private final Node from;
    private final Node to;
    private final Node via; 
    private final List<Record> path;
    private final int time;

    public Journey(Node f, Node t, Node v, List<Record> path, int time) {
        this.from = f;
        this.to = t;
        this.via = v;
        this.path = path;
        this.time = time;
    }

    public Node getFrom() {
        return this.from;
    }

    public int getTime() {
        return this.time;
    }

    public Node getVia() {
        return this.via;
    }

    public Node getTo() {
        return this.to;
    }

    public List<Record> getPath() {
        return this.path;
    }
    @Override
    public boolean equals(Object o) { //checks if passed object is equal to it.
        if (!(o instanceof Journey)) return false;
            Journey j = (Journey) o;
            boolean sameVia = (this.via == null && j.via == null) || (this.via != null && j.via != null && this.via.getName().equals(j.via.getName()));
            return this.from.getName().equals(j.from.getName()) && this.to.getName().equals(j.to.getName()) && sameVia;
        }

    @Override
    public String toString() { //Useful for recents panel in IT3 
        if (this.via == null) return this.from.getName() + " → " + this.to.getName();
        return this.from.getName() + " → " + this.via.getName() + " → " + this.to.getName();
    }
}