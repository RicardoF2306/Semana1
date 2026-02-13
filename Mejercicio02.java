package Modelo;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;

public class Mejercicio02 {

	private DefaultComboBoxModel<String> listacombo;
	private DefaultListModel<String> lista;
	private String[] equipos = { "Necaxa ", "Patriots ", "Real Madrid", "Celtics de Boston", "Yankees" };

	private void inicializarcombo() {
		for (String dato : this.equipos)
			listacombo.addElement(dato);
	}

	private void inicializarlistmodel() {
		for (String dato : this.equipos)
			lista.addElement(dato);
	}

	public Mejercicio02() {
		this.listacombo = new DefaultComboBoxModel();
		this.lista = new DefaultListModel();
		this.inicializarcombo();
		this.inicializarlistmodel();
	}

	public DefaultComboBoxModel<String> getListaCombo() {
		return listacombo;

	}

	public DefaultListModel<String> getLista() {
		return lista;

	}

	public String[] getEquipos() {
		return equipos;

	}

	public String EliminarCombo(int pos1) {
		String c1;
		c1 = listacombo.getElementAt(pos1);
		listacombo.removeAllElements();
		return c1;
	}

	public String EliminarLista(int pos1) {
		String c1;
		c1 = lista.getElementAt(pos1);
		lista.remove(pos1);
		return c1;
	}

	public void AgregarCombo(String info) {
		lista.addElement(info);
	}

	public void AgregarLista(String info) {
		lista.addElement(info);
	}

}
