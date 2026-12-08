package J;

import java.util.LinkedList;
import java.util.List;

import MD.Carta;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;

public class JugadorBriscaBot extends JugadorCartas implements JugarConPuntos {

	private JugadorBrisca jugador;
	private CartaEspanyolaBrisca triunfo;

	public JugadorBriscaBot() {
		jugador = new JugadorBrisca();
		triunfo = null;
	}

	public void setTriunfo(CartaEspanyolaBrisca t) {
		triunfo = t;
	}

	public void cartasGanadas(List<CartaEspanyolaBrisca> b) {
		jugador.cartasGanadas(b);
	}

	public void ponerCarta(CartaEspanyolaBrisca b) {
		jugador.ponerCarta(b);
	}

	public CartaEspanyolaBrisca elegirCarta(List<CartaEspanyolaBrisca> mesa) {
		CartaEspanyolaBrisca b = null;
		List<CartaEspanyolaBrisca> l = null, m = null;

		if (mesa != null && !mesa.isEmpty()) {
			if(contarPuntos(mesa) > 0) {
				if(!(l = palo(triunfo,mesa)).isEmpty() && !(m = paloCartas(triunfo)).isEmpty()) {
					return maior(m);
				}else if(l.isEmpty() && !(m = paloCartas(mesa.get(0))).isEmpty()) {
					return maior(m);
				}
			}
		}

		CartaEspanyolaBrisca br = menor(noPalo(triunfo));
		return br!=null ? br : menorC(jugador.mostrarCartas());
	}

	private int contarPuntos(List<CartaEspanyolaBrisca> mesa) {
		int pt = 0;
		for (CartaEspanyolaBrisca c : mesa) {
			pt += c.pts();
		}
		return pt;
	}

	private boolean tieneTriunfo(List<CartaEspanyolaBrisca> b) {
		for (CartaEspanyola c : b) {
			if (c.mismoPalo(triunfo)) {
				return true;
			}
		}
		return false;
	}
	
	private List<CartaEspanyolaBrisca> palo(CartaEspanyolaBrisca b, List<CartaEspanyolaBrisca> mesa){
		List<CartaEspanyolaBrisca> ce = new LinkedList<>();
		for(Carta c: mesa) {
			if(((CartaEspanyola)c).mismoPalo(b)) {
				ce.add((CartaEspanyolaBrisca)c);
			}
		}
		return ce;
	}
	
	private List<CartaEspanyolaBrisca> paloCartas(CartaEspanyolaBrisca b){
		List<CartaEspanyolaBrisca> ce = new LinkedList<>();
		for(Carta c: jugador.mostrarCartas()) {
			if(((CartaEspanyola)c).mismoPalo(b)) {
				ce.add((CartaEspanyolaBrisca)c);
			}
		}
		return ce;
	}
	
	private List<CartaEspanyolaBrisca> noPalo(CartaEspanyolaBrisca b){
		List<CartaEspanyolaBrisca> ce = new LinkedList<>();
		for(Carta c: jugador.mostrarCartas()) {
			if(!((CartaEspanyola)c).mismoPalo(b)) {
				ce.add((CartaEspanyolaBrisca)c);
			}
		}
		return ce;
	}
	
	private CartaEspanyolaBrisca maior(List<CartaEspanyolaBrisca> b){
		int ptos = 0;
		CartaEspanyolaBrisca c = null;
		for(CartaEspanyolaBrisca ce: b) {
			if(c==null || ce.pts() > ptos) {
				c = ce;
				ptos = ce.pts();
			}
		}
		return c;
	}
	
	private CartaEspanyolaBrisca menor(List<CartaEspanyolaBrisca> b){
		int ptos = 11;
		CartaEspanyolaBrisca c = null;
		for(CartaEspanyolaBrisca ce: b) {
			if(c==null || ce.pts() < ptos) {
				c = ce;
				ptos = ce.pts();
			}
		}
		return c;
	}
	
	private CartaEspanyolaBrisca menorC(List<Carta> b){
		int ptos = 11;
		CartaEspanyolaBrisca c = null, n = null;
		for(Carta ce: b) {
			n = (CartaEspanyolaBrisca) ce;
			if(c==null || n.pts() < ptos) {
				c = n;
				ptos = n.pts();
			}
		}
		return c;
	}
	
	public boolean isVacio() {
		return jugador.isVacio();
	}
	
	public int contarPuntos() {
		return jugador.contarPuntos();
	}

}
