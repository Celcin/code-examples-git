//------------------------------------------------------------------------------------

package controller;
import application.MainMenuApplication;
import application.ValidationPageApplication;
import classes.DatabaseConnector;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

//------------------------------------------------------------------------------------

//CLASS NAME
public class ValidationPageController
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    DatabaseConnector dbConnector;
    String playerType;
    String userName;
    @FXML
    TextField Textfield_UserInput;
    @FXML
    Label Label_ValidationResult;
    @FXML
    Button Button_Continue;
    @FXML
    Button Button_Validate;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public ValidationPageController(DatabaseConnector dbConnector, String playerType)
    {
        this.dbConnector = dbConnector;
        this.playerType =  playerType;
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "VALIDATE" BUTTON IS CLICKED
    public void Button_Validate_EventHandler(ActionEvent actionEvent) throws IOException, SQLException
    {
        if(Objects.equals(this.playerType, "oldPlayer"))
        {
            validatePlayer();
        }
        else
        {
            registerNewUser();
        }
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "CONTINUE" BUTTON IS CLICKED
    public void Button_Continue_EventHandler(ActionEvent actionEvent) throws IOException
    {
        MainMenuController controller = new MainMenuController(this.dbConnector, this.userName);
        MainMenuApplication application = new MainMenuApplication(controller);
        application.start(new Stage());
    }

//------------------------------------------------------------------------------------

    //FUNCTION THAT CHECKS IF THAT PLAYER NAME IS ALREADY REGISTERED
    public void validatePlayer() throws SQLException
    {
        //make sql request
        String userName = Textfield_UserInput.getText();
        String sqlQuery = STR."Select * from Player where PID = '\{userName}'";
        ResultSet result = dbConnector.executeSqlQuery(sqlQuery);

        //check result
        if(result.next()) //username was found
        {
            Label_ValidationResult.setStyle("-fx-text-fill: #0ac50a");
            Label_ValidationResult.setText("The validation was successful. Please continue.");
            Button_Continue.setDisable(false);
            Button_Validate.setDisable(true);
            this.userName = userName;
        }
        else
        {
            Label_ValidationResult.setStyle("-fx-text-fill: red");
            Label_ValidationResult.setText("The username is not registered in the database. Please try again.");
        }
    }

//------------------------------------------------------------------------------------

    //FUNCTION THAT REGISTERS NEW PLAYERS
    public void registerNewUser() throws SQLException
    {
        //make sql request
        String userName = Textfield_UserInput.getText();
        String sqlQuery = STR."Select * from Player where PID = '\{userName}'";
        ResultSet result = dbConnector.executeSqlQuery(sqlQuery);

        //check result
        if(result.next()) //username is already used
        {
            Label_ValidationResult.setStyle("-fx-text-fill: red");
            Label_ValidationResult.setText("The username is already used. Please choose another one.");
        }
        else
        {
            String isertQuery = STR."Insert into Player values('\{userName}')";
            dbConnector.makeUpdates(isertQuery);
            Label_ValidationResult.setStyle("-fx-text-fill: #0ac50a");
            Label_ValidationResult.setText("Your registration was successful. Please continue.");
            Button_Continue.setDisable(false);
            Button_Validate.setDisable(true);
            this.userName = userName;
        }
    }
}