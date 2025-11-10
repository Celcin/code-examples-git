//------------------------------------------------------------------------------------

//IMPORTS
package application;
import classes.DatabaseConnector;
import controller.LoginPageController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

//------------------------------------------------------------------------------------

//CLASS NAME
public class LoginPageApplication extends Application
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    LoginPageController controller;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public LoginPageApplication(LoginPageController controller)
    {
        this.controller = controller;
    }

//------------------------------------------------------------------------------------

    //LOAD UI FILE
    @Override
    public void start(Stage stage) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginPageApplication.class.getResource("/fxml/LoginPageUI.fxml"));
        fxmlLoader.setController(controller);
        Scene scene = new Scene(fxmlLoader.load(), 500, 500);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch();
    }
}