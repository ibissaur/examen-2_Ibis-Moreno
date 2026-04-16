package co.edu.poli.examen2_Moreno.modelo;

public class Seguro_de_Vehiculo extends Seguro {

	private String placa;

	public Seguro_de_Vehiculo (String numero, String fechaExp, boolean estado, Asegurado asegurado, String placa) {
		super(numero, fechaExp, estado, asegurado);
		this.placa = placa;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	@Override
	public String toString() {
		return "Seguro_de_Vehiculo [" + super.toString() + ", placa=" + placa + "]";
	}
}

