package Modelo;

import java.util.Objects;

public class Cpersona {

	private String id;
	private String nombre;
	private String apellido;

	public Cpersona(String nombre, String apellido) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.id = "";
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre + " | Apellido: " + apellido;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Cpersona))
			return false;

		Cpersona otro = (Cpersona) obj;
		if (this.id != null && otro.getId() != null) {
			return this.id.equals(otro.getId());
		}
		return false;
	}
}
