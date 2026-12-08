package P;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;

import MD.Baraja;
import MD.CartaEspanyolaBrisca;
import MD.OPCIONES;

public class JugadoresBrisca extends Multijugador {

	public JugadoresBrisca() {
		Socket s = crearSocket();
		super(s);
		if (s == null) {
			cerrada = true;
		} else {
			enviar(OPCIONES.BRISCA);
		}
	}

	private static Socket crearSocket() {
		Socket server = null;
		try {
			server = new Socket("127.0.0.1", 9999);
		} catch (UnknownHostException uh) {
		} catch (IOException e) {
		}
		return server;
	}

	public CartaEspanyolaBrisca recibirCarta() {
		CartaEspanyolaBrisca c = null;
		Object o = null;
		if (!this.conexionCerrada()) {
			o = recibir();
		}
		if (o != null && o instanceof CartaEspanyolaBrisca co) {
			return co;
		}
		return c;
	}

	public List<CartaEspanyolaBrisca> recibirCartas() {
		List<CartaEspanyolaBrisca> c = null;
		Object o = null;
		if (!this.conexionCerrada()) {
			o = recibir();
		}
		if (o != null && (o instanceof List<?> l) && ((l.isEmpty()) || (l.get(0) instanceof CartaEspanyolaBrisca))) {
			c = (List<CartaEspanyolaBrisca>) o;
		}
		return c;
	}

	public Baraja recibirBaraja() {
		Baraja bar = null;
		Object o = null;
		if (!this.conexionCerrada()) {
			o = recibir();
		}

		if (o != null && o instanceof Baraja b) {
			bar = b;
		}

		return bar;
	}

	public boolean recibirGanador() {
		Boolean b = false;
		Object o = null;
		if (!this.conexionCerrada()) {
			o = recibir();
		}

		if (o != null && o instanceof Boolean bo) {
			b = bo;
		}

		return b;
	}

	public void enviarCarta(CartaEspanyolaBrisca c) {
		if (!this.conexionCerrada()) {
			enviar(c);
		}
	}

	public void enviarPuntos(int pt) {
		if (!this.conexionCerrada()) {
			enviar(pt);
		}
	}

}
