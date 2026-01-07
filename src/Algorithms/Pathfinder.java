package Algorithms;

import java.util.*;
import MapFormation.*;
import MapFormation.Record;

public class Pathfinder {

    private static final double INTERCHANGE_PENALTY = 3.0; // minutes
    private static final double AVERAGE_SPEED = 300.0;     // units per minute

    public static LinkedList<Record> findShortestPath(Graph graph, Node start, Node goal) {

        PriorityQueue<Record> openSet = new PriorityQueue<>();
        Map<Record, Double> gValue = new HashMap<>();

        // Initial record: start node, no line yet
        Record startRecord = new Record(
                start,
                null,
                0.0,
                heuristic(start, goal) / AVERAGE_SPEED,
                null
        ); //creating start record 

        openSet.add(startRecord); //adding in open set
        gValue.put(startRecord, 0.0);

        while (!openSet.isEmpty()) {
            Record current = openSet.poll();

            if (current.getNode().equals(goal)) { //when found create path
                return reconstructRecordPath(current);
            }

            for (Edge edge : graph.getEdges(current.getNode())) { //Same as A* logic used before
                Node nextNode = edge.getToNode(); //get next node and next line
                String nextLine = edge.getLine();

                double penalty = 0.0; //initial penalty is 0 for everyone
                if (current.getLine() != null && !current.getLine().equals(nextLine)) {
                    penalty = INTERCHANGE_PENALTY; //penalty if different next line
                }

                double tentativeG = current.getG() + edge.getWeight() + penalty;

                Record neighbor = new Record(
                        nextNode,
                        nextLine,
                        tentativeG,
                        tentativeG + heuristic(nextNode, goal) / AVERAGE_SPEED,
                        current
                );
                
                /* This type of implementation saves efforts of setting all gValues to infinity
                    at first. If g value is not declared then it is treated as infinity/ 
                    something you can compare with*/
                    
                if (!gValue.containsKey(neighbor) || tentativeG < gValue.get(neighbor)) {
                    gValue.put(neighbor, tentativeG);
                    openSet.add(neighbor);
                }
            }
        }

        return new LinkedList<>(); // no path found
    }

    private static double heuristic(Node a, Node b) {
        return Math.hypot(b.getX() - a.getX(), b.getY() - a.getY());
    }

    public static void printRouteWithInterchanges(List<Record> path) {
        if (path.isEmpty()) return;

        // Print start station
        Record start = path.get(0);
        System.out.println("Start at " + start.getNode().getName());

        for (int i = 1; i < path.size(); i++) {
            Record prev = path.get(i - 1);
            Record curr = path.get(i);

            if (prev.getLine() != null && !prev.getLine().equals(curr.getLine())) {
                System.out.println(
                    "Change from " + prev.getLine() +
                    " line to " + curr.getLine() +
                    " line at " + prev.getNode().getName()
                );
            }

            System.out.println(
                "Travel to " + curr.getNode().getName() +
                " on " + curr.getLine() + " line"
            );
        }
    }


    private static LinkedList<Record> reconstructRecordPath(Record goal) {
        LinkedList<Record> path = new LinkedList<>();

        while (goal != null) {
            path.addFirst(goal);
            goal = goal.getParent();
        }
            return path;
    }

    public static double getTime(List<Record> path) {
        return path.get(path.size() - 1).getG();
    }
}
