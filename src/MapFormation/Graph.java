package MapFormation;

import java.util.*;

public class Graph {

    private HashMap<Node, ArrayList<Edge>> map = new HashMap<>();
    //Will contain all nodes and xonnected edges in the graph

    /* Structure:
        map = {
        A : [A-B: 5-elizabeth, A-C: 10-bakerloo, ...],
        B : [B-A: 5-elizabeth, B-D: 2-northern, ...],
        C : [C-A: 10-bakerloo, C-D: 8-northern, ...],
        D : [D-B: 2-northern, D-C: 8-northern, ...],
        ... 
        }
    */

    public void addNode(Node node) { //Adds stations into the map
        this.map.putIfAbsent(node, new ArrayList<>());
    }

    public void removeNode(Node node) {
        this.map.values().forEach(edges -> edges.removeIf(edge -> edge.getToNode().equals(node))); 
        //removes all edges connected to the node
        this.map.remove(node);
    }

    public Set<Node> getNodes() {
        return this.map.keySet(); // return set of all nodes in 

        //{A, B, C, D, ...}
    }

    public String toString() {
      StringBuilder result = new StringBuilder(); //form output string
      for (Node node : this.map.keySet()) {
        result.append(node.getName()).append(" -> "); //name -> 
        for (Edge edge : this.map.get(node)) {
          result.append(edge.toString()).append(", "); 
          //name -> fromname - toname : weight - line, fromname - toname : weight - line, ...
        }
        result.append("\n"); //adds new line after each node
      }
      return result.toString();
    }


    public void addEdge(Node fromNode, Node toNode, double weight, String line) {
        this.map.get(fromNode).add(new Edge(fromNode, toNode, weight, line)); //adds the edge from fromNode
        //this.map.get(toNode).add(new Edge(toNode, fromNode, weight, line)); //adds the edge from toNode
        //bidirectional edges - so adding both ways
    }

    public void removeEdge(Node fromNode, Node toNode) {
        this.map.get(fromNode).removeIf(edge -> edge.getToNode().equals(toNode)); //removes edge from fromNode
        //this.map.get(toNode).removeIf(edge -> edge.getToNode().equals(fromNode)); //removes edge from toNode
    }



    public ArrayList<Edge> getEdges(Node node) {
        return this.map.get(node);
    }

    public Edge getEdge(Node fromNode, Node toNode) {
        for (Edge edge : this.map.get(fromNode)) {
        if (edge.getToNode().equals(toNode)) {
            return edge;
        }
        }
        return null; // edge not found
    }

}