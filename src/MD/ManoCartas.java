package MD;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class ManoCartas implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private List<Carta> cartas;
	
	public ManoCartas() {
		cartas = new LinkedList<>();
	}
	
	public void ponerCarta(Carta c) {
		if(c!=null) {
			cartas.add(c);
		}
	}
	
	public void elegirCarta(Carta c) {
		if(!cartas.isEmpty() && cartas.contains(c)) {
			cartas.remove(c);
		}
	}
	
	public List<Carta> mostrarCartas(){
		return cartas;
	}
	
	public boolean isVacio() {
		return cartas.isEmpty();
	}

}
