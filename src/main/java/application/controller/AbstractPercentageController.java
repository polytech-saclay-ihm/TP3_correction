package application.controller;

import application.event.PercentageValueListener;
import application.model.Model;
import application.view.ViewInterface;

abstract class AbstractPercentageController<T> implements PercentageValueListener, ViewInterface {
	protected Model model;
	protected T view;

	public AbstractPercentageController(Model model, T view) {
		this.model = model;
		this.view = view;

		update(model.getValue() * 100.0);

		this.model.percentageValueListeners.add(this);
	}

	public void onPercentageValueChanged(double newValue) {
		this.update(Math.round(newValue * 100));
	}

	public abstract void update(double value);

	/**
	 * Permet de modifier la valeur actuelle du pourcentage dans le modèle.
	 * 
	 * @param value La nouvelle valeur du pourcentage.
	 */
	public void setValueWithSnap(double value) {
		if (model.getSnap() != null) {
			value = Math.floor(value / model.getSnap()) * model.getSnap();
		}
		model.setValue(value);
	}

	// /**
	//  * Ajoute un élément implémentant l'interface PercentageValueListener
	//  * à la liste des éléments surveillant le modèle.
	//  * 
	//  * @param percentageValueListener L'élément de type ValueListener à ajouter à la
	//  *                                liste
	//  */
	// public void addPercentageValueListener(PercentageValueListener percentageValueListener) {
	// 	model.percentageValueListeners.add(percentageValueListener);
	// }

	// /**
	//  * Retire un élément implémentant l'interface PercentageValueListener
	//  * de la liste des éléments surveillant le modèle.
	//  * 
	//  * @param percentageValueListener L'élément de type ValueListener à retirer de
	//  *                                la liste
	//  */
	// public void removePercentageValueListener(PercentageValueListener percentageValueListener) {
	// 	model.percentageValueListeners.remove(percentageValueListener);
	// }

}
