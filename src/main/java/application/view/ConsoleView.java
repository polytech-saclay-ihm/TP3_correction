package application.view;

public class ConsoleView extends BaseView {

    public void update(double value) {
        System.out.println("La nouvelle valeur du pourcentage est : " + value + "%");
    }
}
