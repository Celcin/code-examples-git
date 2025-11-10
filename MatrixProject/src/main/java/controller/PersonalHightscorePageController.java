package controller;

import classes.DatabaseConnector;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

//------------------------------------------------------------------------------------

//CLASS NAME
public class PersonalHightscorePageController {

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    DatabaseConnector dbConnector;
    String playerName;
    @FXML
    ComboBox mapSelection;
    @FXML
    Label GameDataTableR1C1;
    @FXML
    Label GameDataTableR1C2;
    @FXML
    Label GameDataTableR1C3;
    @FXML
    Label GameDataTableR1C4;
    @FXML
    Label GameDataTableR2C1;
    @FXML
    Label GameDataTableR2C2;
    @FXML
    Label GameDataTableR2C3;
    @FXML
    Label GameDataTableR2C4;
    @FXML
    Label GameDataTableR3C1;
    @FXML
    Label GameDataTableR3C2;
    @FXML
    Label GameDataTableR3C3;
    @FXML
    Label GameDataTableR3C4;
    @FXML
    Label GameDataTableR4C1;
    @FXML
    Label GameDataTableR4C2;
    @FXML
    Label GameDataTableR4C3;
    @FXML
    Label GameDataTableR4C4;
    @FXML
    Label GameDataTableR5C1;
    @FXML
    Label GameDataTableR5C2;
    @FXML
    Label GameDataTableR5C3;
    @FXML
    Label GameDataTableR5C4;

    ArrayList<Label> row1;
    ArrayList<Label> row2;
    ArrayList<Label> row3;
    ArrayList<Label> row4;
    ArrayList<Label> row5;
    ArrayList<ArrayList<Label>> table;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public PersonalHightscorePageController(DatabaseConnector dbConnector, String userName) throws SQLException {
        this.dbConnector = dbConnector;
        this.playerName = userName;
    }

//------------------------------------------------------------------------------------

    public void initialize()
    {
        try
        {
            row1 = new ArrayList<>(Arrays.asList(GameDataTableR1C1, GameDataTableR1C2, GameDataTableR1C3, GameDataTableR1C4));
            row2 = new ArrayList<>(Arrays.asList(GameDataTableR2C1, GameDataTableR2C2, GameDataTableR2C3, GameDataTableR2C4));
            row3 = new ArrayList<>(Arrays.asList(GameDataTableR3C1, GameDataTableR3C2, GameDataTableR3C3, GameDataTableR3C4));
            row4 = new ArrayList<>(Arrays.asList(GameDataTableR4C1, GameDataTableR4C2, GameDataTableR4C3, GameDataTableR4C4));
            row5 = new ArrayList<>(Arrays.asList(GameDataTableR5C1, GameDataTableR5C2, GameDataTableR5C3, GameDataTableR5C4));
            table = new ArrayList<>(Arrays.asList(row1, row2, row3, row4, row5));

            loadMapData();
            loadGameData();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

//------------------------------------------------------------------------------------

    //LOAD LIST OF MAPS INSIDE COMBO BOX
    public void loadMapData() throws SQLException
    {
        String queryString = "select * from Map";
        ResultSet mapData = this.dbConnector.executeSqlQuery(queryString);
        
        while (mapData.next())
        {
            String name = mapData.getString("Name");
            mapSelection.getItems().add(name);
        }
    }

//------------------------------------------------------------------------------------

    public void fillTable(ResultSet resultSet) throws SQLException
    {
        int rowIndex = 0;
        while (resultSet.next() && rowIndex <= 4)
        {
            String mapName = resultSet.getString("Name");
            String highscore = String.valueOf(resultSet.getInt("Highscore"));
            String time = String.valueOf(resultSet.getInt("Time"));
            String date = resultSet.getString("Date");

            ArrayList<Label> row = table.get(rowIndex);
            row.get(0).setText(mapName);
            row.get(1).setText(highscore);
            row.get(2).setText(time);
            row.get(3).setText(date);

            rowIndex++;
        }
    }

//------------------------------------------------------------------------------------

    public void clearTable()
    {
        for(ArrayList<Label> row : table)
        {
            for(Label label : row)
            {
                label.setText("");
            }
        }
    }

//------------------------------------------------------------------------------------

    public void loadGameData() throws SQLException
    {
        //get sql query result
        String query = STR."select Map.Name, Game.Highscore, Game.Time, Game.date from Game join Map on Game.MID = Map.MID where Game.PID = '\{this.playerName}' order by Game.Highscore DESC, Game.Time LIMIT 5";
        ResultSet gameData = this.dbConnector.executeSqlQuery(query);

        fillTable(gameData);
    }

//------------------------------------------------------------------------------------

    public void loadGameDataAfterMapSelection() throws SQLException {
        String map = mapSelection.getValue().toString();
        String query = STR."select Map.Name, Game.Highscore, Game.Time, Game.date from Game join Map on Game.MID = Map.MID where Game.PID = '\{this.playerName}' and Map.Name = '\{map}' order by Game.Highscore DESC, Game.Time LIMIT 5";
        ResultSet gameData = this.dbConnector.executeSqlQuery(query);
        clearTable();
        fillTable(gameData);
    }
}