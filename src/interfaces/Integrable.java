package interfaces;

@FunctionalInterface
public interface Integrable {
	// Fonction unaire sur double
	public double f(double x);
	// Calcule l'integrale de la fonction sur l'intervalle [a,b] 
	// séparé en n intervalles de longueur (a+b)/n selon la méthode des trapèzes  
	// source: https://progresser-en-maths.com/la-methode-des-trapezes-cours-formule-et-exercices-corriges/
	public default double integr(double a, double b, double n) {
		double h = (b-a)/n;
		double s = (f(a) + f(b)) / 2;
		for (int i = 1; i < n; i++) {
			s += f(a + i * h);
		}
		return h * s;
	}
	
	
}
