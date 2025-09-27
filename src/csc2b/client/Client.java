package csc2b.client;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * @author 222127212
 * @version p6
 * client class communicates with server and shows output through gui
 */


public class Client extends Application
{
	/**
	 * static main
	 * @param args
	 */
    public static void main(String[] args)
    {
    	launch(args);
    }

	@Override
	public void start(Stage primaryStage) throws Exception {
		//create the ClientPane, set up the Scene and Stage
				primaryStage.setScene(new Scene(new BUKAClientPane(),300,300));
				primaryStage.show();
	}
}
