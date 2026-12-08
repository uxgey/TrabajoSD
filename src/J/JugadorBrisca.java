package J;

import java.util.LinkedList;
import java.util.List;
import MD.CartaEspanyolaBrisca;

public class JugadorBrisca extends JugadorCartas implements JugarConPuntos {

	private List<CartaEspanyolaBrisca> cartasGanadas;

	public JugadorBrisca() {
		super();
		cartasGanadas = new LinkedList<>();
	}

	public void cartasGanadas(List<CartaEspanyolaBrisca> carta) {
		if (carta != null) {
			cartasGanadas.addAll(carta);
		}
	}
	
	public int contarPuntos() {
		int ptos = 0;
		
		for(CartaEspanyolaBrisca ceb: cartasGanadas) {
			ptos += ceb.pts();
		}
		
		return ptos;
	}

}
