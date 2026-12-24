/**
 * Programa: Calculadora simple con interfaz gráfica
 * Autor: Garavito Hormaza
 * Johan Camilo Fecha: 02/05/2026
 */
package GUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.Border;
import java.awt.*;
import Logica.*;

public class Ventana extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNumero1;
	private JTextField txtNumero2;
	private JButton btnSumar, btnDividir, btnRestar, btnMultiplicar;
	private JLabel lblResultado;
	private Border defaultBorder1, defaultBorder2;

	public Ventana() {
		setTitle("Calculadora");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(764, 595);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(39, 39, 39));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitle = new JLabel("Calculadora");
		lblTitle.setForeground(new Color(5, 239, 192));
		lblTitle.setFont(new Font("Serif", Font.BOLD, 40));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitle.setBounds(10, 17, 728, 47);
		contentPane.add(lblTitle);

		JLabel lbl1 = new JLabel("1.Digite el primer numero");
		lbl1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lbl1.setForeground(new Color(5, 239, 192));
		lbl1.setBounds(159, 148, 230, 47);
		contentPane.add(lbl1);
		txtNumero1 = new JTextField();
		txtNumero1.setBounds(421, 161, 150, 28);
		contentPane.add(txtNumero1);
		defaultBorder1 = txtNumero1.getBorder();

		JLabel lbl2 = new JLabel("2.Digite el segundo numero");
		lbl2.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lbl2.setForeground(new Color(5, 239, 192));
		lbl2.setBounds(159, 206, 252, 33);
		contentPane.add(lbl2);
		txtNumero2 = new JTextField();
		txtNumero2.setBounds(421, 212, 150, 28);
		contentPane.add(txtNumero2);
		defaultBorder2 = txtNumero2.getBorder();
		// Operaciones: cuatro botones en una fila (Sumar Dividir Restar Multiplicar)
		btnSumar = new JButton("Sumar");
		btnSumar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnSumar.setBounds(153, 277, 101, 36);
		contentPane.add(btnSumar);

		btnDividir = new JButton("Dividir");
		btnDividir.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnDividir.setBounds(486, 277, 101, 36);
		contentPane.add(btnDividir);

		btnRestar = new JButton("Restar");
		btnRestar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRestar.setBounds(264, 277, 101, 36);
		contentPane.add(btnRestar);

		btnMultiplicar = new JButton("Multiplicar");
		btnMultiplicar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnMultiplicar.setBounds(375, 277, 101, 36);
		contentPane.add(btnMultiplicar);
		JLabel lblResText = new JLabel("El resultado de la Operacion es:");
		lblResText.setVerticalAlignment(SwingConstants.BOTTOM);
		lblResText.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblResText.setHorizontalAlignment(SwingConstants.CENTER);
		lblResText.setForeground(new Color(5, 239, 192));
		lblResText.setBounds(159, 363, 267, 36);
		contentPane.add(lblResText);

		lblResultado = new JLabel("");
		lblResultado.setVerticalAlignment(SwingConstants.BOTTOM);
		lblResultado.setForeground(new Color(255, 0, 128));
		lblResultado.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblResultado.setBounds(437, 352, 204, 47);
		contentPane.add(lblResultado);

		// Acción al presionar calcular
		// Asignar acciones a cada botón de operación
		btnSumar.addActionListener(e -> performOperationInternal("SUMA"));
		btnRestar.addActionListener(e -> performOperationInternal("RESTA"));
		btnMultiplicar.addActionListener(e -> performOperationInternal("MULT"));
		btnDividir.addActionListener(e -> performOperationInternal("DIV"));

		// No asignar botón por defecto: Enter no activará ninguna operación
	}

	// Ejecuta la operación indicada por el código op (SUMA, RESTA, MULT, DIV)
	private void performOperationInternal(String op) {
		// Restaurar bordes y limpiar resultado
		txtNumero1.setBorder(defaultBorder1);
		txtNumero2.setBorder(defaultBorder2);
		lblResultado.setText("");

		String s1 = txtNumero1.getText();
		String s2 = txtNumero2.getText();
		if (s1 == null || s1.trim().isEmpty()) {
			txtNumero1.setBorder(new LineBorder(Color.RED, 2));
			JOptionPane.showMessageDialog(this, "El primer número está vacío", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (s2 == null || s2.trim().isEmpty()) {
			txtNumero2.setBorder(new LineBorder(Color.RED, 2));
			JOptionPane.showMessageDialog(this, "El segundo número está vacío", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		double n1, n2;
		try {
			n1 = Double.parseDouble(s1.trim().replace(',', '.'));
		} catch (NumberFormatException ex) {
			txtNumero1.setBorder(new LineBorder(Color.RED, 2));
			JOptionPane.showMessageDialog(this, "Formato inválido en primer número", "Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}
		try {
			n2 = Double.parseDouble(s2.trim().replace(',', '.'));
		} catch (NumberFormatException ex) {
			txtNumero2.setBorder(new LineBorder(Color.RED, 2));
			JOptionPane.showMessageDialog(this, "Formato inválido en segundo número", "Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		Calculadora calc;
		switch (op) {
		case "SUMA":
			calc = new Suma(n1, n2);
			break;
		case "RESTA":
			calc = new Resta(n1, n2);
			break;
		case "MULT":
			calc = new Multiplicacion(n1, n2);
			break;
		case "DIV":
			calc = new Division(n1, n2);
			break;
		default:
			return;
		}
		try {
			double res = calc.operacion();
			// Mostrar resultado con 2 decimales
			lblResultado.setText(String.format("%.2f", res));
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Error inesperado", "Error", JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Ventana v = new Ventana();
			v.setVisible(true);
		});
	}
}
