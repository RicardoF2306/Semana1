package Vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class Vejercicioclase01 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField t2;
	private JTextField t1;
	private JButton bAgregar;
	private JButton bSalir;
	private JLabel label1;
	private JLabel label2;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	public Vejercicioclase01() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 546, 394);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		t1 = new JTextField();
		t1.setBounds(202, 32, 116, 22);
		t1.setColumns(10);
		contentPane.add(t1);

		t2 = new JTextField();
		t2.setBounds(202, 82, 116, 22);
		contentPane.add(t2);
		t2.setColumns(10);

		bAgregar = new JButton("Agregar");
		bAgregar.setBounds(375, 31, 97, 25);
		contentPane.add(bAgregar);

		bSalir = new JButton("Salir");
		bSalir.setBounds(375, 81, 97, 25);
		contentPane.add(bSalir);

		label1 = new JLabel("Nombre Profesor");
		label1.setBounds(12, 35, 139, 16);
		contentPane.add(label1);

		label2 = new JLabel("Apellido");
		label2.setBounds(12, 85, 139, 16);
		contentPane.add(label2);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 170, 506, 172);
		contentPane.add(scrollPane);

		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}

	public JButton bsalir() {
		return bSalir;
	}

	public JButton bagregar() {
		return bAgregar;
	}

	public String getT1_text() {
		return t1.getText();
	}

	public String getT2_text() {
		return t2.getText();
	}

	public void limparText() {
		t1.setText("");
		t2.setText("");
		t1.requestFocus();
	}

	public void setTr(String mensaje) {
		textArea.setText(mensaje);
	}

}
