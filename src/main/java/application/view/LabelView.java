package application.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LabelView extends BaseView {
	@FXML
	public Label label;

	@FXML
	public void initialize() {
	}

	public void update(double value) {
		label.setText(value + "%");
	}

}