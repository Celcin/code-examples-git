//------------------------------------------------------------------------------------

package controller;
import application.PersonalHightscorePageApplication;
import classes.DatabaseConnector;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

//------------------------------------------------------------------------------------

//CLASS NAME
public class MainMenuController
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    DatabaseConnector dbConnector;
    String playerName;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public MainMenuController(DatabaseConnector dbConnector, String userName)
    {
        this.dbConnector = dbConnector;
        this.playerName = userName;
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "START GAME" BUTTON IS CLICKED
    public void Button_StartGame_EventHandler(ActionEvent actionEvent) throws IOException, SQLException
    {
        String pythonScriptPath = "D:/School/Raspberry_Pi/MatrixProject/src/main/resources/python/MatrixControll.py";
        String[] cmd = {"python3", pythonScriptPath, this.playerName};
        ProcessBuilder processBuilder = new ProcessBuilder(cmd);

        try
        {
            Process process = processBuilder.start();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "SHOW HIGHSCORE" BUTTON IS CLICKED
    public void Button_ShowHighscore_EventHandler(ActionEvent actionEvent) throws IOException, SQLException
    {
        PersonalHightscorePageController controller = new PersonalHightscorePageController(this.dbConnector, this.playerName);
        PersonalHightscorePageApplication application = new PersonalHightscorePageApplication(controller);
        application.start(new Stage());
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "SHOW RANKING" BUTTON IS CLICKED
    public void Button_ShowRanking_EventHandler(ActionEvent actionEvent) throws IOException, SQLException
    {

    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "EXIT" BUTTON IS CLICKED
    public void Button_Exit_EventHandler(ActionEvent actionEvent) throws IOException, SQLException
    {
        this.dbConnector.closeConnection();
        System.exit(0);
    }
}