package Servidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

import MD.Carta;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;

public class JuegaServ extends JugadorServidorBrisca {

	private Socket c;
	private ObjectInputStream in;
	private ObjectOutputStream out;
	private boolean cerrada;

	public JuegaServ(Socket s, ObjectOutputStream out, ObjectInputStream in) {
		c = s;
		this.in = in;
		this.out = out;
		cerrada = false;
	}

	@Override
	public void enviarCarta(Carta Brisca) {
		try {
			if (c != null && !c.isClosed()) {
				out.writeObject(Brisca);
				out.flush();
			}
		} catch (IOException e) {
			cerrada = true;
		}

	}

	@Override
	public void enviarCartas(List<CartaEspanyolaBrisca> cartas) {
		try {
			if (c != null && !c.isClosed()) {
				out.writeObject(cartas);
				out.flush();
			}
		} catch (IOException e) {
			cerrada = true;
		}

	}

	@Override
	public CartaEspanyolaBrisca recibirCarta() {
		CartaEspanyolaBrisca cb = null;
		try {
			if (c != null && !c.isClosed()) {
				cb = (CartaEspanyolaBrisca) in.readObject();
			}
		} catch (IOException io) {
			cerrada = true;
		} catch (ClassNotFoundException e) {}
		return cb;
	}

	@Override
	public int recibirPuntos() {
		int ptos = 0;
		try {
			if (c != null && !c.isClosed()) {
				ptos = (Integer) in.readObject();
			}
		} catch (IOException io) {
			cerrada = true;
		} catch (ClassNotFoundException e) {}
		return ptos;
	}

	public void enviarGanador(boolean b) {
		try {
			if (c != null && !c.isClosed()) {
				out.writeObject(b);
				out.flush();
			}
		} catch (IOException e) {
			cerrada = true;
		}
	}

	public void cerrar() {
		try {
			if (c != null) {
				c.close();
			}
		} catch (IOException io) {
		}
	}

	public boolean conexionCerrada() {
		return cerrada || c == null || c.isClosed();
	}

}
