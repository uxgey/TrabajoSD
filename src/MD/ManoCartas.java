package MD;

import java.util.LinkedList;
import java.util.List;

public class ManoCartas {
	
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

}
