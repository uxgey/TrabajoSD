package LN;

import java.util.LinkedList;
import java.util.List;

import J.JugadorBrisca;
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
		CartaEspanyolaBrisca cb;
		if (!other.conexionCerrada()) {
			for (int i = 0; i < 3; i++) {
				if (!other.conexionCerrada() && (cb = other.recibirCarta())!=null) {
					jugador.ponerCarta(cb);
				}
			}
			triunfo = other.recibirCarta();
		}
	}

	public void anyadirCartasGanadas() {
		if (!other.conexionCerrada()) {
			List<CartaEspanyolaBrisca> cartas = other.recibirCartas();
			if (cartas != null) {
				jugador.cartasGanadas(cartas);
			}
		}
	}

	public List<Carta> mostrarCartas() {
		return jugador.mostrarCartas();
	}

	public void elegirCarta(CartaEspanyolaBrisca c) {
		if (!other.conexionCerrada() && c != null) {
			other.enviarCarta(c);
			jugador.elegirCarta(c);
		}
	}

	public boolean ponerCarta() {
		if (!other.conexionCerrada()) {
			CartaEspanyolaBrisca ce = other.recibirCarta();
			if (ce != null) {
				jugador.ponerCarta(ce);
				return true;
			}
		}
		return false;
	}

	public boolean isVacio() {
		return jugador.isVacio();
	}

	public CartaEspanyola triunfo() {
		return triunfo;
	}

	public List<CartaEspanyolaBrisca> mostrarMesa() {
		if (!other.conexionCerrada()) {
			return other.recibirCartas();
		}
		return new LinkedList<>();
	}

	public boolean determinarGanador() {
		if (!other.conexionCerrada()) {
			other.enviarPuntos(jugador.contarPuntos());
			return other.recibirGanador();
		}
		return false;
	}

	public boolean cerrada() {
		return other.conexionCerrada();
	}

	public void cerrar() {
		other.cerrar();
	}
}
