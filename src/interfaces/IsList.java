package interfaces;

import java.util.function.BiFunction;

public interface IsList<E, L extends IsList<E,L>> {
	L add(E x); // ajout en tête
	
	// si this n'est pas obtenu par ajout (liste vide) -> renvoie z
	// sinon -> applique la fonction f sur l'élément ajouté et la structure AVANT ajout
	//       => (x :: r) -> f(x,r)
	<T> T cases(T z, BiFunction<E,L,T> f); 
	
	
	public default boolean isEmpty() {
		return cases(true,(x,r) -> false);
	}
	
	
}
