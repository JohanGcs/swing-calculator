package Logica;

/**
 * Clase base para operaciones aritméticas. Las subclases deben implementar
 * el método operacion() usando los operandos a y b.
 */
public abstract class Calculadora {

    protected double a;
    protected double b;
    public Calculadora() {
    }

    /**
     * Constructor que inicializa los operandos.
     */
    public Calculadora(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public void setOperandos(double a, double b) {
        this.a = a;
        this.b = b;
    }

    // Implementar en las subclases la operación concreta
    public abstract double operacion();
}
