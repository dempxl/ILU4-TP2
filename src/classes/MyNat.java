package classes;

import java.util.function.Function;

import interfaces.HasPlus;

// Ici la classe ne peut pas être générique (avoir un type N)
// N peut être n'importe quoi, or HasPlus exige que N soit un type qui implémente HasPlus<N>
// Ce qui casse la contrainte

// Le type de MyNat doit implémenter la méthode abstraite inhérité HasSucc<MyNat>.cases(...)
// On doit alors redéfinir les méthodes
public class MyNat implements HasPlus<MyNat>{
	private int nat;
	
	public MyNat(int nat) {
		this.nat = nat;
	}

	@Override
	public MyNat succ() {
		return new MyNat(nat+1);
	}

	@Override
	public <T> T cases(T x, Function<MyNat, T> f) {
		if(nat == 0) {
			// renvoie x si this n'est pas un succ
			return x;
		}
		else {
			// f(p) si this est le succ de p
			// p étant le prédecesseur
			return f.apply(new MyNat(nat-1));
		}
	}
	
	@Override
	public String toString() {
		return String.valueOf(nat);
	}

}
