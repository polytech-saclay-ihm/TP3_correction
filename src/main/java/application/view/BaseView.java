package application.view;

import application.event.PercentageValueListener;
import application.model.Model;

public class BaseView implements PercentageValueListener {
    private Model model;

    public void setModel(Model model) {
        this.model = model;
        if (model == null) {
            this.model.percentageValueListeners.remove(this);
        } else {
            update(model.getValue() * 100.0);
            this.model.percentageValueListeners.add(this);
        }
    }

    public Model getModel() {
        return this.model;
    }

    /**
	 * Met à jour la vue en accord avec la valeur du pourcentage donnée en paramètre.
	 * 
	 * @param value La valeur du pourcentage à représenter dans la vue
	 */
    public void update(double value) {
    };

    public void onPercentageValueChanged(double newValue) {
		this.update(Math.round(newValue * 100));
	}

}
