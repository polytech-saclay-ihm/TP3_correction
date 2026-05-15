package application.view;

import application.event.PercentageValueListener;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;

public class SliderView extends BaseView{
	@FXML
	public Slider slider;

	@FXML
	public void initialize() {
	}

	public void update(double value) {
        slider.setValue(value);
    }
}
