package MD;

import java.io.Serializable;

public class CartaEspanyola extends Carta implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private ValorEspanyola valor;
	private PaloEspanyola palo;
	
	public CartaEspanyola(ValorEspanyola v,PaloEspanyola p) {
		valor = v;
		palo = p;
	}
	
	public boolean mismoPalo(CartaEspanyola c) {
		return c!=null ? palo.equals(c.palo) : false;
	}
	
	public boolean maiorValor(CartaEspanyola c) {
		return c!=null ? valor.maior(c.valor) : false; 
	}
	
	public String toString() {
		return "[" + valor + " " + palo + "]";
	}

	@Override
	public boolean equals(Object c) {
		if(c==null) {
			return false;
		}
		if(c == this) {
			return true;
		}
		
		if(c.getClass().equals(this.getClass())) {
			CartaEspanyola ce = (CartaEspanyola) c;
			return valor.equals(ce.valor) && palo.equals(ce.palo);
		}
		return false;
	}

}
