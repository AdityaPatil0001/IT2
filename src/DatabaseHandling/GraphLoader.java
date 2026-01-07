package DatabaseHandling;

import MapFormation.*;
import DatabaseHandling.*;

import java.sql.*;
import java.util.HashMap;

/*
    Responsible for translating relational database records into a Graph data structure.
 */

public class GraphLoader {

    public static Graph loadGraph(Database db) throws SQLException {

        Graph graph = new Graph();
        // HashMap provides lookup to link connections to Station objects via their IDs
        HashMap<Integer, Node> nodeMap = new HashMap<>(); 

        String stationQuery = "SELECT id, name, x, y FROM Stations";
        Statement stmt = db.getConnect().createStatement();
        ResultSet rs = stmt.executeQuery(stationQuery);

        while (rs.next()) {
            // Instantiate Node with coordinates and name
            Node node = new Node(rs.getInt("x"), rs.getInt("y"), rs.getString("name"));
            node.setID(rs.getInt("id"));
            
            // Register node in the main graph
            graph.addNode(node);
            // Store in temporary map for efficient lookup during the edge-loading 
            nodeMap.put(node.getID(), node);
        }

        rs.close(); // Dispose of station result set before re-using for connections

        
        // SQL Join combines connection data with line names for a complete path description
        String connectionQuery = 
            "SELECT Connections.fromId, Connections.toId, Connections.time, Lines.name " +
            "FROM Connections " +
            "JOIN Lines ON Connections.lineId = Lines.id";

        rs = stmt.executeQuery(connectionQuery); 

        while (rs.next()) { 
            // Retrieve previously created Node objects using database Foreign Keys
            Node from = nodeMap.get(rs.getInt("fromId")); 
            Node to = nodeMap.get(rs.getInt("toId"));
            int time = rs.getInt("time");
            String line = rs.getString("name");

            // Validation: Only create an edge if both associated nodes were successfully loaded
            if (from != null && to != null) {
                graph.addEdge(from, to, time, line);
            }
        }

        //close all open objects which are not needed
        rs.close();
        stmt.close();

        return graph;
    }
}