package Run;

import MapFormation.Edge;
import MapFormation.Node;
import MapFormation.Graph;
import DatabaseHandling.Database;
import DatabaseHandling.Dataloader;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import Algorithms.Pathfinder;
import DatabaseHandling.GraphLoader;
import MapFormation.Record;

public class Main {
    public static void main(String[] args) throws Exception {
        Database db = new Database();
        Graph graph = GraphLoader.loadGraph(db);
        List<Node> stationList = new ArrayList<>(graph.getNodes());

        Node a = stationList.get(0);
        Node b = stationList.get(1);

        //Get 2 random nodes for testing
        LinkedList<Record> path = Pathfinder.findShortestPath(graph, a, b);

        Pathfinder.printRouteWithInterchanges(path);
        System.out.println(Pathfinder.getTime(path));
        
        // for (Node n: stations){
        //     ArrayList<Edge> edges = graph.getEdges(n);
        //     edges.forEach(e -> System.out.println(e));
        // }

        

        

        
        //creating tables 

        // String stationTable = "CREATE TABLE IF NOT EXISTS Stations (" + //Validation - only create not present
        //         "id INTEGER PRIMARY KEY," + //indexed id
        //         "name TEXT NOT NULL," + //station name which cannot be empty
        //         "x INTEGER NOT NULL," + //x-coord
        //         "y INTEGER NOT NULL" + //y-coord
        //         ");"; 

        // String lineTable = "CREATE TABLE IF NOT EXISTS Lines (" + //Validation - only create not present
        //         "id INTEGER PRIMARY KEY," + //indexed id
        //         "name TEXT NOT NULL," + //Line name which cannot be empty
        //         "color TEXT NOT NULL" + //Line colour: Bakerloo->Brown, Central->Red etc
        //         ");";        
        
        // String connectionsTable = "CREATE TABLE IF NOT EXISTS Connections (" + //Validation - only create not present
        //     "id INTEGER PRIMARY KEY," + //indexed id
        //     "fromId INTEGER NOT NULL," + // station id (source)
        //     "toId INTEGER NOT NULL," + // station id (destination)
        //     "lineId INTEGER NOT NULL," + // line id
        //     "time INTEGER NOT NULL," + // travel time in minutes (or desired unit)
        //     "FOREIGN KEY(fromId) REFERENCES Stations(id)," +
        //     "FOREIGN KEY(toId) REFERENCES Stations(id)," +
        //     "FOREIGN KEY(lineId) REFERENCES Lines(id)" +
        //     ");";
        
        
        // String recentsTable = "CREATE TABLE IF NOT EXISTS Recents (" + //Validation - only create not present
        //     "id INTEGER PRIMARY KEY," + //indexed id
        //     "fromId INTEGER NOT NULL," + // station id (source)
        //     "toId INTEGER NOT NULL," + // station id (destination)
        //     "FOREIGN KEY(fromId) REFERENCES Stations(id)," +
        //     "FOREIGN KEY(toId) REFERENCES Stations(id)" +
        //     ");";

        
        // db.updateDB(stationTable);
        // db.updateDB(lineTable);
        // db.updateDB(connectionsTable);
        // db.updateDB(recentsTable); 
        
        // db.updateDB("DELETE FROM Stations");
        // db.updateDB("DELETE FROM Lines");
        // db.updateDB("DELETE FROM Connections");
        // Dataloader.loadAll(db);

        db.close();
    }
}
