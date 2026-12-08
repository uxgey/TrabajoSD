package MD;

import java.io.Serializable;

public class CartaEspanyolaBrisca extends CartaEspanyola implements Serializable {

	private static final long serialVersionUID = 11L;
	private int puntos;
	
	public CartaEspanyolaBrisca(ValorEspanyola v, PaloEspanyola p) {
		super(v,p);
		puntos = (v.ordinal() == 0 ? 11 : (v.ordinal() == 2 ? 10 : (v.ordinal() > 6 ? v.ordinal() - 5 : 0)));
	}
	
	public int pts() {
		return puntos;
	}
	
	public boolean maiorValor(CartaEspanyola carta) {
		if(carta==null) return false;
		if(carta == this) return true;
		
		if(carta instanceof CartaEspanyolaBrisca ceb) {
			if(ceb.puntos == puntos) {
				return super.maiorValor(carta);
			}else {
				return puntos > ceb.puntos;
			}
		}
		return false;
	}
	
}
