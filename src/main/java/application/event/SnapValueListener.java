package application.event;

public interface SnapValueListener{
	/**
	 * Réagit à un changement de la valeur du snap dans le modèle.
	 * 
	 * @param event l'évenement correspondant à ce changement
	 */
	public void onSnapValueChanged(Double newValue);
}
