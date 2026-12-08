package LN;

import java.util.List;

import J.JugadorBrisca;
import J.JugarCartas;
import MD.Carta;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;
import P.JugadoresBrisca;

public class PartidaBrisca {
	
	private JugadoresBrisca other;
	private JugadorBrisca jugador;
	private CartaEspanyolaBrisca triunfo;
	
	public PartidaBrisca() {
		other = new JugadoresBrisca();
		jugador = new JugadorBrisca();
		for(int i = 0; i < 3; i++) {
			jugador.ponerCarta(other.recibirCarta());
		}
		triunfo = other.recibirCarta();
	}
	
	public void anyadirCartasGanadas() {
		List<CartaEspanyolaBrisca> cartas = other.recibirCartas();
		if(cartas!=null) {
			jugador.cartasGanadas(cartas);
		}
	}
	
	public List<Carta> mostrarCartas(){
		return jugador.mostrarCartas();
	}

	public void elegirCarta(CartaEspanyolaBrisca c) {
		other.enviarCarta(c);
		jugador.elegirCarta(c);
	}

	public boolean ponerCarta() {
		CartaEspanyolaBrisca ce = other.recibirCarta();
		if(ce!=null) {
			jugador.ponerCarta(ce);
			return true;
		}
		return false;
	}

	public boolean isVacio() {
		return jugador.isVacio();
	}
	
	public CartaEspanyola triunfo() {
		return triunfo;
	}
	
	public List<CartaEspanyolaBrisca> mostrarMesa(){
		return other.recibirCartas();
	}
	
	public boolean determinarGanador() {
		other.enviarPuntos(jugador.contarPuntos());
		return other.recibirGanador();
	}
	
	public boolean cerrada() {
		return other.conexionCerrada();
	}
	
	public void cerrar() {
		other.cerrar();
	}
}
