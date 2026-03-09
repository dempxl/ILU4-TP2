package interfaces;

import java.util.function.Function;

@FunctionalInterface
public interface Expr<V> {
	int eval(Function<V,Integer> env);
	
	
	// ATTENTION: ici on ne peut pas juste écrire Expr<V> Var (V v)
	// puisque le type est static il faut re-définir V juste après static
	public static<V> Expr<V> Var (V v) {
		// env -> param de eval
		// v -> var capturée
		return env -> env.apply(v);
	}
	
	// Ici on cherche à pouvoir faire : Expr<Integer> e3 = e1.add(e2);
	public default Expr<V> add(Expr<V> e) {
		return env -> this.eval(env) + e.eval(env);
	}
	
	public default Expr<V> mul(Expr<V> e) {
		return env -> this.eval(env) * e.eval(env);
	}
	
}
