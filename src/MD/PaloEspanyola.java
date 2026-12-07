package MD;

import java.io.Serializable;

public enum PaloEspanyola  implements Serializable {
	
	ORO("ORO"), ESPADAS("ESPADAS"), COPAS("COPAS"), BASTOS("BASTOS");
	
	private String nombre;
	
	private PaloEspanyola(String nombre) {
		this.nombre = nombre;
	}
	
	public boolean equals(PaloEspanyola p) {
		return p!=null ? p.ordinal() == ordinal() : false;
	}
	
	public boolean maior(PaloEspanyola p) {
		return p!=null ? ordinal()>p.ordinal() : false;
	}
	
	public String toString() {
		return nombre;
	}

}
