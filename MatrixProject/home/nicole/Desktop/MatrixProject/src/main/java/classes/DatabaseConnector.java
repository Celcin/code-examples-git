package classes;
import java.sql.*;

public class DatabaseConnector
{

//------------------------------------------------------------------------------------

    //member variables
    final String dbURL;
    Connection connection;

//------------------------------------------------------------------------------------

    //constructor
    public DatabaseConnector(String dbURL)
    {
        this.dbURL = dbURL;
        getConnection();
    }

//------------------------------------------------------------------------------------

    public void getConnection()
    {
        try
        {
            this.connection = DriverManager.getConnection(this.dbURL);
            this.connection.setAutoCommit(false);
            this.connection.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
            System.out.println("Connection to database established.");
        }
        catch (SQLException e)
        {
            System.out.println("Unable to connect to database.");
            throw new RuntimeException(e);
        }
    }

//------------------------------------------------------------------------------------

    public void closeConnection()
    {
        try
        {
            if (this.connection != null)
            {
                this.connection.close();
                System.out.println("Connection to database closed.");
            }
        }
        catch (SQLException e)
        {
            System.out.println("Error closing database connection.");
            throw new RuntimeException(e);
        }
    }

//------------------------------------------------------------------------------------

    //return the result of SQL queries
    public ResultSet executeSqlQuery(String query)
    {
        try
        {
            Statement statement = this.connection.createStatement();
            return statement.executeQuery(query);
        }
        catch (SQLException e)
        {
            System.out.println("Error executing SQL query: " + query);
            throw new RuntimeException(e);
        }
    }

//------------------------------------------------------------------------------------

    public void makeUpdates(String updateQuery)
    {
        try
        {
            Statement statement = this.connection.createStatement();
            statement.executeUpdate(updateQuery);
            connection.commit();
            System.out.println("Update executed successfully.");
        }
        catch (SQLException e)
        {
            System.out.println(STR."Error executing SQL query: \{updateQuery}");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}