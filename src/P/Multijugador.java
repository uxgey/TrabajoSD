package P;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public abstract class Multijugador {

	private Socket cliente;
	private ObjectInputStream in;
	private ObjectOutputStream out;
	protected boolean cerrada;

	protected Multijugador(Socket server) {
		cliente = server;
		try {
			cliente.setSoTimeout(1200000);
			out = new ObjectOutputStream(server.getOutputStream());
			out.flush();

			in = new ObjectInputStream(server.getInputStream());
			cerrada = false;
		} catch (IOException e) {
			cerrada = true;
		}

	}

	public Object recibir() {
		Object o = null;
		try {
			if (!cliente.isClosed()) {
				o = in.readObject();
			}
		} catch (ClassNotFoundException e) {
		} catch (IOException e) {
			cerrada = true;
		}

		return o;
	}

	public void enviar(Object o) {
		try {
			if (!cerrada && !cliente.isClosed()) {
				out.writeObject(o);
				out.flush();
			}
		} catch (IOException e) {
			cerrada = true;
		}
	}
	
	public boolean conexionCerrada() {
		return cerrada || cliente.isClosed();
	}
	
	public void cerrar() {
		try {
			if(cliente!=null) {
				cliente.close();
			}
		}catch(IOException io) {}
	}

}
