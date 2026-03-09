package interfaces;

import java.util.function.Function;

public interface HasSucc<N extends HasSucc<N>> {
	N succ(); // renvoie le successeur de l'objet courant
	<T> T cases(T x, Function<N,T> f); // renvoie x si this n'est pas un successeur, f(p) si this est le successeur de p
	
	public default boolean isSucc() {
		// si this n'est pas un succ -> retourne false
		// si this est un succ de p -> retourne true
		// on a pas besoin de connaitre p
		return cases(false, p -> true);
	}
	
	// Concrètement ici on cherche p (définit comme le prédécesseur de this)
	public default HasSucc<N> pred() {
		// si il exsite un predecesseur de this -> retourne lui même
		// sinon -> retourne this
		return cases(this, x -> x);
	}
	
}
