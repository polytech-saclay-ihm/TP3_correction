package application.view;

import javafx.fxml.FXML;

public class AppView {
	// Quand on include un fxml dans un autre, on peut accéder au controleur du fxml inclus en utilisant son id + "Controller".
	// Par exemple, percentageSlider.fxml est inclus dans app.fxml avec l'id "includedSlider".
	// Donc on peut accéder à son controleur fxml (SliderView) en utilisant "includedSliderController".
	@FXML
	public SliderView includedSliderController;
    
    @FXML
    public LabelView includedLabelController;
    
    @FXML
    public PieChartView includedPieChartController;
	
	@FXML
	public void initialize() {
	}

}