package Logica;


public class Multiplicacion extends Calculadora {

	public Multiplicacion() {
		this.a = 0;
		this.b = 0;
	}

	public Multiplicacion(double a, double b) {
		this.a = a;
		this.b = b;
	}

	@Override
	public double operacion() {
		return a * b;
	}
}
