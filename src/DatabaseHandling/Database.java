package DatabaseHandling;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.io.IOException;


public class Database {

    final String FILENAME = "StationsData.db"; //database name
    private String url; //url to connect to database
    private File file; //file object to actually create db
    private Connection connect; //connect to url
    private Statement statement; //statement to execute queries

    public Database() throws IOException, SQLException {
        
        this.file = new File("src/DatabaseHandling/" + this.FILENAME); //set up file reference
        this.url = "jdbc:sqlite:" + this.file.getAbsolutePath(); //create url to reference db

        if (!file.exists()) { //
            file.createNewFile(); //create new db if not present
            System.out.println("Database created");
        } else {
            System.out.println("Database already present");
        }

        connect(); //connect to db
    }

    public void connect() throws SQLException { //connect to db
        try {
            this.connect = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage()); //print error message if connection fails
        }
    }

    public Connection getConnect() {
        return this.connect;
    }

    public void close() {
        try {
            if (this.connect != null && !this.connect.isClosed()) {
                this.connect.close();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public ResultSet getRecordSet(String query) throws SQLException { //takes in query 
        ResultSet result = null; //initialize result set - will be returned later
        try {
            this.statement = connect.createStatement(); //create statement object
            result = this.statement.executeQuery(query); //execute query and store results
        } catch (SQLException e) {
        System.out.println(e.getMessage()); //print error message if query fails
        }
        return result; //return result set
    }

    public void updateDB(String query) throws SQLException { 
        //execute queries which don't return data like INSERT, UPDATE, DELETE
        try {
            this.statement = connect.createStatement();
            this.statement.executeUpdate(query);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}


//Plan:
//1. Create a Database class to handle database operations.
//2. Create tables in db
//3. Get data - add manually in text file 
//4. Create methods to read and write data to/from db in dataloader class

//5. Create methods to get data from db in other classes as needed

