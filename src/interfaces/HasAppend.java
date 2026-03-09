package interfaces;

public interface HasAppend<E, L extends HasAppend<E,L>> extends IsList<E, L> {
	
	public default HasAppend<E,L> append(HasAppend<E,L> l) {
		// cas initial: la liste this est vide on renvoie l
		// cas récursif: on ajoute tout les éléments de this dans l 
		//    => on ajoute l'élém x à l et on appel append sur le reste de la liste
		//	     jusqu'à ne plus rien avoir
		return cases(l, (x,r) -> r.append(l.add(x)));		
	}

	
}
