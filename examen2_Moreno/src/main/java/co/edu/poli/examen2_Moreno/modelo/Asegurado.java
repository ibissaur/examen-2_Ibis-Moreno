package co.edu.poli.examen2_Moreno.modelo;

public class Asegurado {
	
	private String id_Asegurado;

	private String nombre;

	public Asegurado(String id_Asegurado, String nombre) {
		this.id_Asegurado = id_Asegurado;
		this.nombre = nombre;
	}

	public String getId_Asegurado() {
		return id_Asegurado;
	}

	public void setId_Asegurado(String id) {
		this.id_Asegurado = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return id_Asegurado + ", " + nombre;
	}
}
