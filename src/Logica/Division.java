package Logica;


public class Division extends Calculadora {

	public Division() {
		this.a = 0;
		this.b = 0;
	}

	public Division(double a, double b) {
		this.a = a;
		this.b = b;
	}

	@Override
	public double operacion() {
		if (b == 0) {
			throw new IllegalArgumentException("División por cero no permitida");
		}
		return a / b;
	}
}
