package MapFormation;

public class Node {
    private int x; // x-coordinate of the node
    private int y; // y-coordinate of the node
    private String name; //name of the station
    private int id; //station id in databse

    public Node(int x, int y, String name) { // constructor - setting node up
        this.x = x;
        this.y = y;
        this.name = name;
    }

    public void setID(int id) {
        this.id = id; //sets the ID from database
    }

    public int getID() {
        return this.id; //returns the ID for querying
    }

    public String getName() { //returns the name of the station
        return this.name;
    }

    public double getX() { //returns the x-coordinate of the node
        return this.x;
    }

    public double getY() { //returns the y-coordinate of the node
        return this.y;
    }

    public String toString() { //When used, returns information in readable format.
        return this.name + " (" + this.x + ", " + this.y + ")";
    }

    /*
    Node waterloo = new Node(10, 30, "London Waterloo");
    System.out.println(waterloo.toString());

    Output: London Waterloo (10.0, 30.0)
    */
}
