package application.controller;

import application.model.Model;
import application.view.LabelView;

public class LabelController extends AbstractPercentageController<LabelView> {
    public LabelController(Model model, LabelView view) {
        super(model, view);
        // view.label.setText(0.5 + "%");
    }

    public void update(double value) {
		view.label.setText(value + "%");
	}
}