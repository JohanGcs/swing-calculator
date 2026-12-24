package Logica;


public class Resta extends Calculadora {

	public Resta() {
		this.a = 0;
		this.b = 0;
	}

	public Resta(double a, double b) {
		this.a = a;
		this.b = b;
	}

	@Override
	public double operacion() {
		return a - b;
	}
}
