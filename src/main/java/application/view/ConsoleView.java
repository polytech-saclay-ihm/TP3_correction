package application.view;

import application.event.PercentageValueListener;
import application.model.Model;

public class ConsoleView extends BaseView {
    public void update(double value) {
        System.out.println("La nouvelle valeur du pourcentage est : " + value + "%");
    }
}
