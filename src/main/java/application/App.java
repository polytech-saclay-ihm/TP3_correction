package application;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import application.controller.ConsoleController;
import application.controller.LabelController;
import application.controller.PieChartController;
import application.controller.SliderController;
import application.model.Model;
import application.view.ConsoleView;
import application.view.LabelView;
import application.view.PieChartView;
import application.view.SliderView;

public class App {
	Model model;

	LabelView labelView;
	PieChartView pieChartView;
	SliderView sliderView;
	ConsoleView consoleView;

	LabelController labelController;
	SliderController sliderController;
	PieChartController pieChartController;
	ConsoleController consoleController;

	Node labelViewRoot;
	Node sliderViewRoot;
	Node pieChartViewRoot;

	Parent root;

	public App(Model model) throws Exception {
		// On crée le modèle
		this.model = model;

		// On crée les vues
		FXMLLoader loader1 = new FXMLLoader(getClass().getResource("percentageLabel.fxml"));
        FXMLLoader loader2 = new FXMLLoader(getClass().getResource("percentageSlider.fxml"));
        FXMLLoader loader4 = new FXMLLoader(getClass().getResource("percentagePiechart.fxml"));

		// On initialise l'interface utilisateur
		labelViewRoot = loader1.load();
		sliderViewRoot = loader2.load();
		pieChartViewRoot = loader4.load();

		labelView = loader1.getController();
		sliderView = loader2.getController();
		pieChartView = loader4.getController();
		consoleView = new ConsoleView();
		
		// On connecte les vues MVC au modèle.
        labelView.setModel(model);
        sliderView.setModel(model);
        pieChartView.setModel(model);
		consoleView.setModel(model);

        // On crée les controleurs MVC en leur passant le modèle et la vue.
        labelController = new LabelController(model, labelView);
        sliderController = new SliderController(model, sliderView);
        pieChartController = new PieChartController(model, pieChartView);
        consoleController = new ConsoleController(model, consoleView);

		initialiserUI();
	}

	/**
	 * Initialise l'interface utilisateur (UI) de l'application.
	 */
	private void initialiserUI() {
		VBox root = new VBox();
		this.root = root;

		Label label = new Label("Percentage: ");
		labelViewRoot.setDisable(true);

		// On crée un sous-Pane pour le label et sa valeur (labelView)
		HBox northPanel = new HBox();
		northPanel.getChildren().addAll(label, labelViewRoot);

		// On définit l'espacement entre les différents éléments du Pane
		root.setSpacing(30);
		VBox.setMargin(root, new Insets(15, 15, 15, 15));
		root.setAlignment(Pos.CENTER);

		// On ajoute tous les éléments au Pane
		root.getChildren().addAll(northPanel, pieChartViewRoot, sliderViewRoot);

		// On rend la fenêtre visible
		root.setVisible(true);
	}
}
