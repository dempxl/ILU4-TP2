package interfaces;

public interface HasPlus<N extends HasPlus<N>> extends HasSucc<N>{
	
	// let rec add n m = if n = 0 then m else 1+add (n-1) m
	default N add(N m) {
		// if n = 0 -> m
		// else -> 1 + add((n-1) m)
		// [n est la valeur de base, succ() correspond au n-1]
		return cases(m,n -> n.add(m).succ());
		
	}
	
}
