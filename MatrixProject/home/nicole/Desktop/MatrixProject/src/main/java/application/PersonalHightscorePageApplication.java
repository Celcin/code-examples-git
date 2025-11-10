//------------------------------------------------------------------------------------

//IMPORTS
package application;
import classes.DatabaseConnector;
import controller.PersonalHightscorePageController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

//------------------------------------------------------------------------------------

//CLASS NAME
public class PersonalHightscorePageApplication extends Application
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    PersonalHightscorePageController controller;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR
    public PersonalHightscorePageApplication(PersonalHightscorePageController controller)
    {
        this.controller = controller;
    }

//------------------------------------------------------------------------------------

    //LOAD UI FILE
    @Override
    public void start(Stage stage) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(PersonalHightscorePageApplication.class.getResource("/fxml/PersonalHighscoreUINew.fxml"));
        fxmlLoader.setController(controller);
        Scene scene = new Scene(fxmlLoader.load(), 500, 500);
        stage.setTitle("Personal Highscore");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch();
    }
}
