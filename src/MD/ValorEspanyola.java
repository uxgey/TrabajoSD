package MD;

import java.io.Serializable;

public enum ValorEspanyola implements Serializable {

	UNO("UNO"), DOS("DOS"), TRES("TRES"), CUATRO("CUATRO"), CINCO("CINCO"), SEIS("SEIS"), SIETE("SIETE"), SOTA("SOTA"),
	CABALLO("CABALLO"), REY("REY");

	private String nombre;

	private ValorEspanyola(String nombre) {
		this.nombre = nombre;
	}

	public boolean maior(ValorEspanyola p) {
		return p != null ? ordinal() > p.ordinal() : false;
	}

	public String toString() {
		return nombre;
	}

}
