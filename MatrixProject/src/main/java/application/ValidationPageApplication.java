//------------------------------------------------------------------------------------

//IMPORTS
package application;
import classes.DatabaseConnector;
import controller.ValidationPageController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

//------------------------------------------------------------------------------------

//CLASS NAME
public class ValidationPageApplication extends Application
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    ValidationPageController controller;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public ValidationPageApplication(ValidationPageController controller)
    {
        this.controller = controller;
    }

//------------------------------------------------------------------------------------

    //LOAD UI FILE
    @Override
    public void start(Stage stage) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(ValidationPageApplication.class.getResource("/fxml/PlayerValidationUI.fxml"));
        fxmlLoader.setController(controller);
        Scene scene = new Scene(fxmlLoader.load(), 500, 500);
        stage.setTitle("Registration");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch();
    }
}