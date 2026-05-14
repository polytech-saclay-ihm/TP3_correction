package application.controller;

import application.model.Model;
import application.view.SliderView;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

public class SliderController extends AbstractPercentageController<SliderView> {

    public SliderController(Model model, SliderView sliderView) {
        super(model, sliderView);

        // Initialisation des gestionnaires d'événements.
		view.slider.valueProperty().addListener(new ChangeListener<Number>() {
			@Override
			public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
				setValueWithSnap(view.slider.getValue() / 100.0);
			}
		});
	}

    public void update(double value) {
        view.slider.setValue(value);
    }
}
