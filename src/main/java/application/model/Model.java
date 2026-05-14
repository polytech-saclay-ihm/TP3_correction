package application.model;

import application.event.PercentageValueListener;
import application.event.SnapValueListener;

import java.util.ArrayList;

public class Model {
	private double percentageValue;
	private Double snapValue;
	public ArrayList<PercentageValueListener> percentageValueListeners;
	public ArrayList<SnapValueListener> snapValueListeners;

	public Model(double initialValue, double initialSnap) {
		percentageValueListeners = new ArrayList<>();
		snapValueListeners = new ArrayList<>();
		setValue(initialValue);
		setSnap(initialSnap);
	}


	/**
	 * Permet d'obtenir la valeur actuelle du pourcentage.
	 * 
	 * @return La valeur actuelle du pourcentage
	 */
	public double getValue() {
		return percentageValue;
	}

	/**
	 * Permet de modifier la valeur actuelle du pourcentage.
	 * 
	 * @param value La nouvelle valeur du pourcentage
	 */
	public void setValue(double value) {
		if (valueIsOK(value)) {
			percentageValue = value;
			/**
			 * Signale que la valeur actuelle du pourcentage à changé.
			 */
			for (PercentageValueListener percentageValueListener: percentageValueListeners) {
				percentageValueListener.onPercentageValueChanged(value);
			}
		} else {
			throw (new IllegalArgumentException(
					"La valeur entrée en paramètre n'est pas un pourcentage compris entre 0 et 1 (value = " + value
							+ ")."));
		}
	}

	public void setSnap(Double value) {
		snapValue = value;
		/**
		 * Signale que la valeur actuelle du snap à changé.
		 */
		for (SnapValueListener snapValueListener: snapValueListeners) {
			snapValueListener.onSnapValueChanged(value);
		}
	}

	public Double getSnap() {
		return snapValue;
	}

	/**
	 * Teste si une valeur est un pourcentage compris entre 0 et 1.
	 * 
	 * @param value La valeur a tester
	 * @return "true" si la valeur est comprise entre 0 et 1, "false" sinon
	 */
	public boolean valueIsOK(double value) {
		return ((0.0F <= value) && (value <= 1.0F));
	}
}
