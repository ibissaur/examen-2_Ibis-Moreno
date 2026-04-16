package co.edu.poli.examen2_Moreno.modelo;

public class Seguro_de_Vida extends Seguro {

		private double montoCobertura;

		public Seguro_de_Vida(String numero, String fechaExp, boolean estado, Asegurado asegurado, double montoCobertura) {
			super(numero, fechaExp, estado, asegurado);
			this.montoCobertura = montoCobertura;
		}

		public double getMontoCobertura() {
			return montoCobertura;
		}

		public void setMontoCobertura(double montoCobertura) {
			this.montoCobertura = montoCobertura;
		}

		@Override
		public String toString() {
			return "Seguro_de_Vida [" + super.toString() + ", montoCobertura=" + montoCobertura + "]";
		}
	}


