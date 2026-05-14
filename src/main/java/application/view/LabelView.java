package application.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LabelView {
	@FXML
	public Label label;
	
	@FXML
	public void initialize() {
		System.out.println("LabelView initialized : " + label.getText());
	}
}