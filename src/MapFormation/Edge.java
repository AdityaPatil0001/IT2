package MapFormation;

public class Edge {
    private Node fromNode; // node the edge is coming from
    private Node toNode; // node the edge is going to
    private double weight; // weight of edge (time in minutes)
    private String line; // line name the edge belongs to

    public Edge(Node fromNode, Node toNode, double weight, String line) {
        this.fromNode = fromNode;
        this.toNode = toNode;
        this.weight = weight;
        this.line = line;
    }

    public double getWeight() { //returns travel timeon the edge in minutes
        return this.weight;
    }

    public String getLine() { //returns the line name
        return this.line;
    }

    public Node getFromNode() { //returns the node the edge is coming from
        return this.fromNode;
    }

    public Node getToNode() { //returns the node the edge is going to
        return this.toNode;
    }

    public String toString() { //returns readable output of the edge
        return this.fromNode.getName() + " - " + this.toNode.getName() + " : " + this.weight + " - " + this.line;
    }

    /*
        Edge watToWest = new Edge(waterloo, westminster, 3, "Jubilee");
        System.out.println(watToWest.toString());

        Output: London Waterloo-Westminster:3.0-Jubilee 
        */
}
