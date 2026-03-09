package main;

import interfaces.Integrable;
import classes.List;
import classes.MyNat;
import interfaces.Expr;

public class main1 {

	public static void main(String[] args) {
		// 1. Intégrales
		// Attention, ici il ne faut pas mettre Function<Double,Double>
		// Car on veut appliquer la fonction qui est dans Integrable
		Integrable f1 = x -> x * x;
		Integrable f2 = Math::sin;
		System.out.println((f1).integr(0.0,10.0,10.0-0.0));
		System.out.println((f2).integr(0, Math.PI, Math.PI-0));
		
		// 2. Expressions
		Expr<Integer> x = Expr.Var(2);
		Expr<Integer> y = Expr.Var(5);
		Expr<Integer> expr = x.mul(x).add(y); // x*x+y => 2*2+5 = 9
		System.out.println(expr.eval(res -> res)); // res -> res permet juste de renvoyer le résultat 
		
		// 3. Entiers
		MyNat n1 = new MyNat(2);
		MyNat n2 = new MyNat(3);
		System.out.println("Somme:"+n1.add(n2)); // affiche 5
		
		// 4. Listes
		List<String> l = List.emptyList();
		l = l.add("a").add("b").add("c");
		System.out.println("lng:"+l.length());
	}

}
