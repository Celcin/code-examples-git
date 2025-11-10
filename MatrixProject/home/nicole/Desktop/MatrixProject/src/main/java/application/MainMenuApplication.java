//------------------------------------------------------------------------------------

//IMPORTS
package application;
import classes.DatabaseConnector;
import controller.MainMenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

//------------------------------------------------------------------------------------

//CLASS NAME
public class MainMenuApplication extends Application
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    MainMenuController controller;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public MainMenuApplication(MainMenuController controller)
    {
        this.controller = controller;
    }

//------------------------------------------------------------------------------------

    //LOAD UI FILE
    @Override
    public void start(Stage stage) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(MainMenuApplication.class.getResource("/fxml/MainMenuUI.fxml"));
        fxmlLoader.setController(controller);
        Scene scene = new Scene(fxmlLoader.load(), 500, 500);
        stage.setTitle("Main Menu");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch();
    }
}