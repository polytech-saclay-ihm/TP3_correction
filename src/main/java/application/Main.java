package application;

import application.controller.ConsoleController;
import application.controller.LabelController;
import application.controller.PieChartController;
import application.controller.SliderController;
import application.model.Model;
import application.view.AppView;
import application.view.ConsoleView;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) throws Exception {
        //On crée le modèle (MVC)
        Model modele = new Model(0.4, 0.01);

        createWindow(primaryStage, "MVC 1", modele);
        Stage secondStage = new Stage();
        createWindow(secondStage, "MVC 2", modele);
	}

    // This method contains the "Blueprint" for your window
    private void createWindow(Stage stage, String title, Model modele) throws Exception{
        //On crée la vue (MVC)
        //On prépare le fichier FXML en définissant son controlleur comme étant la vue (MVC).
        FXMLLoader loader = new FXMLLoader(getClass().getResource("app.fxml"));
        //On charge le fichier FXML, il appellera la méthode *initialize()* de la vue (MVC)
        Parent root = loader.load();
        //On crée la scène
        Scene scene = new Scene(root);
        
        // On récupère la vue (MVC), qui est également le controleur FXML, créé par le FXMLLoader.
        AppView appView = loader.getController();
        
        //On crée le contrôleur (MVC)
        // Attention, appView.includedLabelController correspond au controleur (fxml) donc à la vue (MVC), là où LabelController est bien le contrôleur (MVC).
        LabelController labelController = new LabelController(modele, appView.includedLabelController);
        SliderController sliderController = new SliderController(modele, appView.includedSliderController);
        PieChartController pieChartController = new PieChartController(modele, appView.includedPieChartController);
        ConsoleController consoleController = new ConsoleController(modele, new ConsoleView());
        //On définit cette scène comme étant la scène de notre première fenêtre
        stage.setScene(scene);
        //On rend cette fenêtre visible
        stage.show();
    }

	public static void main(String[] args) {
		launch(args);
	}
}

// import javafx.application.Application;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.scene.layout.StackPane;
// import javafx.stage.Stage;

// public class MultiWindowApp extends Application {

//     @Override
//     public void start(Stage primaryStage) {
//         // 1. Create the first window
//         createWindow(primaryStage, "Window One");

//         // 2. Create the second window
//         // We create a new Stage object because each window needs its own stage
//         Stage secondStage = new Stage();
//         createWindow(secondStage, "Window Two");
//         secondStage.show(); 
//     }

//     // This method contains the "Blueprint" for your window
//     private void createWindow(Stage stage, String title) {
//         stage.setTitle(title);

//         // Define your UI layout here
//         Label label = new Label("Hello! I am a window.");
//         StackPane root = new StackPane(label);
//         Scene scene = new Scene(root, 300, 200);

//         stage.setScene(scene);
//         stage.show();
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }
// }