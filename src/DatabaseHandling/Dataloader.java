package DatabaseHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.*;

public class Dataloader {

    //Files with data 

    private static final String STATIONS_FILE = "src/DatabaseHandling/stations.txt";
    private static final String LINES_FILE = "src/DatabaseHandling/lines.txt";
    private static final String CONNECTIONS_FILE = "src/DatabaseHandling/data.txt";   
   
    public static void loadAll(Database db) throws Exception {
        loadStations(db);
        loadLines(db);
        loadConnections(db);
    }

    private static void loadStations(Database db) throws Exception {
        String sql = "INSERT INTO Stations (name, x, y) VALUES (?, ?, ?)";
        try (
            BufferedReader br = new BufferedReader(new FileReader(STATIONS_FILE));
            PreparedStatement ps = db.getConnect().prepareStatement(sql) //set up prepared statement
        ) {
            String line; 
            while ((line = br.readLine()) != null) { //read until the last line
                String[] p = line.split(","); //split line into individual data by ","
                if (p.length != 3) {
                    continue; //ignore results with more than 3 field (might be due to error while filling)
                }
                ps.setString(1, p[0].trim());
                ps.setInt(2, Integer.parseInt(p[1].trim()));
                ps.setInt(3, Integer.parseInt(p[2].trim()));
                ps.executeUpdate(); //execute query - add stations in db
            }
        }
    }

    private static void loadLines(Database db) throws Exception {
        String query = "INSERT OR IGNORE INTO Lines (name, color) VALUES (?, ?)";
        try (
            BufferedReader br = new BufferedReader(new FileReader(LINES_FILE));
            PreparedStatement ps = db.getConnect().prepareStatement(query)
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(","); //split line into individual data by ","
                if (p.length != 2) { //ignore results with more than 3 field (might be due to error while filling)
                    continue;
                }
                ps.setString(1, p[0].trim()); //remove trailing zeros
                ps.setString(2, p[1].trim());
                ps.executeUpdate(); //execute query - add lines in db
            }
        }
    }

    private static void loadConnections(Database db) throws Exception {
        String query = "INSERT INTO Connections (fromId, toId, lineId, time) VALUES (?, ?, ?, ?)";
        try (
            BufferedReader br = new BufferedReader(new FileReader(CONNECTIONS_FILE));
            PreparedStatement ps = db.getConnect().prepareStatement(query)
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(","); //split line into individual data by ","
                if (p.length != 4) { //check if valid format
                    continue;
                }

                int fromId = getStationId(db, p[0].trim()); //trim() to reduce trailing zeros
                int toId = getStationId(db, p[1].trim());
                int lineId = getLineId(db, p[2].trim());
                int time = Integer.parseInt(p[3].trim());

                ps.setInt(1, fromId);
                ps.setInt(2, toId);
                ps.setInt(3, lineId);
                ps.setInt(4, time);
                ps.executeUpdate();
            }
        }
    }

    //Helper functions needed to obtain ID of station and line

    private static int getStationId(Database db, String name) throws SQLException {
        String sql = "SELECT id FROM Stations WHERE name = ?";
        try (PreparedStatement ps = db.getConnect().prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return rs.getInt("id"); //returns ID in integer format
        }
    }

    private static int getLineId(Database db, String name) throws SQLException {
        String query = "SELECT id FROM Lines WHERE name = ?";
        try (PreparedStatement ps = db.getConnect().prepareStatement(query)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery(); //get the result
            return rs.getInt("id");
        } 
    }
}





















// package DatabaseHandling;

// import java.io.BufferedReader;
// import java.io.FileReader;
// import java.sql.*;

// public class Dataloader {

//     private static final String STATIONS_FILE = "src/DatabaseHandling/stations.txt";
//     private static final String LINES_FILE = "src/DatabaseHandling/lines.txt";
//     private static final String CONNECTIONS_FILE = "src/DatabaseHandling/connections.txt";   
   
    
//     public static void loadAll(Database db) throws Exception {
//         loadStations(db);
//         loadLines(db);
//         loadConnections(db);
//     }

//     private static void loadStations(Database db) throws Exception {
//         try (BufferedReader br = new BufferedReader(new FileReader(STATIONS_FILE))) {
//             String line; 
//             while ((line = br.readLine()) != null) { //read until the last line
//                 String[] p = line.split(","); //split line into individual data by ","
//                 if (p.length != 3) { //ignore results with more than 3 field (might be due to error while filling)
//                     continue;
//                 }
//                 String query = "INSERT INTO Stations (name, x, y) VALUES (" + p[0].trim() + "," + Integer.parseInt(p[1].trim()) + "," + Integer.parseInt(p[2].trim()) + ")";
//                 db.updateDB(query); //execute query - add stations in db
//             }
//         }
//     }

//     private static void loadLines(Database db) throws Exception {
//         try (BufferedReader br = new BufferedReader(new FileReader(LINES_FILE))) {
//             String line;
//             while ((line = br.readLine()) != null) {
//                 String[] p = line.split(",");
//                 if (p.length != 2) { //check if appropriate format else ignore
//                     continue;
//                 };
//                 String query = "INSERT INTO Lines (name, color) VALUES (" + p[0].trim() + "," + p[1].trim() + ")";
//                 db.updateDB(query); //execute query - add lines in db
//             }
//         }
//     }

//     private static void loadConnections(Database db) throws Exception {
//         try (BufferedReader br = new BufferedReader(new FileReader(CONNECTIONS_FILE))) {
//             String line;
//             while ((line = br.readLine()) != null) {
//                 String[] p = line.split(",");
//                 if (p.length != 4) {
//                     continue;
//                 }

//                 int fromId = getStationId(db, p[0].trim());
//                 int toId = getStationId(db, p[1].trim());
//                 int lineId = getLineId(db, p[2].trim());
//                 int time = Integer.parseInt(p[3].trim());

//                 String query = "INSERT INTO Connections (fromId, toId, lineId, time) VALUES (" + fromId + ", " + toId + ", " + lineId + ", " + time + ")";
//                 db.updateDB(query);
//             }
//         }
//     }

//     private static int getStationId(Database db, String name) throws SQLException {
//         String query = "SELECT id FROM Stations WHERE name = " + name; 
//         ResultSet rs = db.getRecordSet(query); //get the result
//         if (!rs.next()) { //handle if output is empty
//             throw new SQLException("Station not found: " + name);
//         }
//         return rs.getInt("id"); 
//     }

//     private static int getLineId(Database db, String name) throws SQLException {
//         String query = "SELECT id FROM Lines WHERE name = " + name;
//         ResultSet rs = db.getRecordSet(query); //get the result 
//         if (!rs.next()) { //handle if output is empty
//             throw new SQLException("Line not found: " + name);
//         }
//         return rs.getInt("id");
//     }
// }
