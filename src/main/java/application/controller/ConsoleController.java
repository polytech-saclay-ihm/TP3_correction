package application.controller;

import application.model.Model;
import application.view.ConsoleView;

public class ConsoleController extends AbstractPercentageController<ConsoleView> {
    public ConsoleController(Model model, ConsoleView view) {
        super(model, view);
    }

    public void update(double value) {
        System.out.println("La nouvelle valeur du pourcentage est : " + value + "%");
    }
}
