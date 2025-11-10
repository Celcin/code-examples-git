//------------------------------------------------------------------------------------

package controller;
import application.ValidationPageApplication;
import classes.DatabaseConnector;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

//------------------------------------------------------------------------------------

//CLASS NAME
public class LoginPageController
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    DatabaseConnector dbConnector;
    String playerType = null;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public LoginPageController(DatabaseConnector dbConnector)
    {
        this.dbConnector = dbConnector;
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "NEW PLAYER" BUTTON IS CLICKED
    public void Button_NewPlayer_EventHandler(ActionEvent actionEvent) throws IOException
    {
        this.playerType = "newPlayer";
        ValidationPageController controller = new ValidationPageController(this.dbConnector, this.playerType);
        ValidationPageApplication application = new ValidationPageApplication(controller);
        application.start(new Stage());
    }

//------------------------------------------------------------------------------------

    //EVENT HANDLER WHEN "LOGIN" BUTTON IS CLICKED
    public void Button_Login_EventHandler(ActionEvent actionEvent) throws IOException
    {
        this.playerType = "oldPlayer";
        ValidationPageController controller = new ValidationPageController(this.dbConnector, this.playerType);
        ValidationPageApplication application = new ValidationPageApplication(controller);
        application.start(new Stage());
    }
}