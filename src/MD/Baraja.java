package MD;

import java.io.Serializable;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class Baraja implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Deque<Carta> cartas;
	
	public Baraja() {
		cartas = new LinkedList<>();
	}
	
	public void ponerCarta(Carta c) {
		if(c!=null) {
			cartas.add(c);
		}
	}
	
	public Carta sacarCarta() {
		return cartas.pollFirst();
	}
	
	public void barajar() {
		Collections.shuffle((List<?>) cartas);
	}
	
	public boolean isVacio() {
		return cartas.isEmpty();
	}

}
