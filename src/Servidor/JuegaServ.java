package Servidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

import MD.Carta;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;

public class JuegaServ extends JugadorServidorBrisca {
	
	private ObjectInputStream in;
	private ObjectOutputStream out;
	public JuegaServ(ObjectOutputStream out, ObjectInputStream in) {
		this.in=in;
		this.out = out;
	}

	@Override
	public void enviarCarta(Carta Brisca) {
		try {
			out.writeObject(Brisca);
			out.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void enviarCartas(List<CartaEspanyolaBrisca> cartas) {
		try {
			out.writeObject(cartas);
			out.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public CartaEspanyolaBrisca recibirCarta() {
		CartaEspanyolaBrisca c = null;
		try {
			c = (CartaEspanyolaBrisca) in.readObject();
		}catch(IOException io) {
			io.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return c;
	}

	@Override
	public int recibirPuntos() {
		int ptos = 0;
		try {
			ptos = (Integer) in.readObject();
		}catch(IOException io) {
			io.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return ptos;
	}
	
	public void enviarGanador(boolean b) {
		try {
			out.writeObject(b);
			out.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
