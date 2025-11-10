//------------------------------------------------------------------------------------

package classes;
import application.LoginPageApplication;
import controller.LoginPageController;
import javafx.application.Application;
import javafx.stage.Stage;
import java.net.URISyntaxException;
import java.net.URL;

//------------------------------------------------------------------------------------

public class Main extends Application
{

    @Override
    public void start(Stage primaryStage) throws Exception
    {

//------------------------------------------------------------------------------------

        // Obtain the database file's path as a string
        String dbFilePath = "jdbc:sqlite:" + "/home/nicole/Desktop/MatrixProject/src/main/resources/database/MatrixProject.db";

        //initialize DatabaseConnector class object
        DatabaseConnector databaseConnector = new DatabaseConnector(dbFilePath);

//------------------------------------------------------------------------------------

        LoginPageController controller = new LoginPageController(databaseConnector);
        LoginPageApplication application = new LoginPageApplication(controller);
        application.start(primaryStage);
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}