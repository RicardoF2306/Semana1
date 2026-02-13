package Vista;

import javax.swing.*;
import java.awt.*;

public class Vejercicioclase02 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel panelprincipal;
	private JComboBox comboBox;
	private JList listadesplegable;
	private JScrollPane scrollPane;
	private JTextField Tdato;
	private JButton Bagregar;
	private JButton Beliminar;
	private JButton Bsalir;

	public Vejercicioclase02() {
		initComponents();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(514, 349);
		setLocationRelativeTo(null);
	}

	private void initComponents() {

		panelprincipal = new JPanel();
		panelprincipal.setLayout(null);

		comboBox = new JComboBox();
		comboBox.setBounds(30, 30, 150, 25);

		Tdato = new JTextField();
		Tdato.setBounds(30, 150, 100, 25);
		scrollPane = new JScrollPane();
		scrollPane.setBounds(280, 13, 180, 60);

		Bagregar = new JButton("Agregar");
		Bagregar.setBounds(180, 150, 100, 25);

		Beliminar = new JButton("ELIMINAR");
		Beliminar.setBounds(180, 200, 100, 25);

		Bsalir = new JButton("Salida");
		Bsalir.setBounds(310, 200, 100, 25);

		panelprincipal.add(comboBox);
		panelprincipal.add(scrollPane);

		listadesplegable = new JList();
		scrollPane.setViewportView(listadesplegable);
		panelprincipal.add(Tdato);
		panelprincipal.add(Bagregar);
		panelprincipal.add(Beliminar);
		panelprincipal.add(Bsalir);

		getContentPane().add(panelprincipal);
	}

	public JList getListadesplegable() {
		return this.listadesplegable;
	}

	public JComboBox getComboBox() {
		return this.comboBox;
	}

	public JTextField getTdato() {
		return this.Tdato;
	}

	public void limpiarText() {
		this.Tdato.setText("");
	}

	public JButton getBagregar() {
		return this.Bagregar;
	}

	public JButton getBeliminar() {
		return this.Beliminar;
	}

	public JButton getBsalir() {
		return this.Bsalir;
	}

}