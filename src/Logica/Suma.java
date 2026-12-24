package Logica;


public class Suma extends Calculadora {

	public Suma() {
		this.a = 0;
		this.b = 0;
	}

	public Suma(double a, double b) {
		this.a = a;
		this.b = b;
	}

	@Override
	public double operacion() {
		return a + b;
	}
}



