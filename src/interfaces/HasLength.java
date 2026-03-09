package interfaces;


// HasLength est une spécialité de IsList
// Donc L doit être le type concret final 
// Et le type concert doit implémenter HasLength
public interface HasLength<E,L extends HasLength<E,L>> extends IsList<E,L>{

	
	public default int length() {
		// Il faut le visualiser comme une récursion:
		// cases([cas vide], [cas récursif])
		// - cas ou la liste est vide -> 0
		// - cas ou la liste n'est pas vide -> on applique cases sur la liste moins l'élem courant
		// x est de type E
		// reste est de type L
		// le résultat doit être un Integer
		return cases(0,(x, reste) -> 1 + reste.length());
	}

}
