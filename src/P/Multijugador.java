package P;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public abstract class Multijugador {

	private Socket cliente;
	private ObjectInputStream in;
	private ObjectOutputStream out;

	protected Multijugador(Socket server) {
		cliente = server;
		try {
			cliente.setSoTimeout(1200000);
			out = new ObjectOutputStream(server.getOutputStream());
			out.flush();

			in = new ObjectInputStream(server.getInputStream());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public Object recibir() {
		Object o = null;
		try {
			if (!cliente.isClosed()) {
				o = in.readObject();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return o;
	}

	public void enviar(Object o) {
		try {
			if (!cliente.isClosed()) {
				out.writeObject(o);
				out.flush();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean conexionCerrada() {
		return cliente.isClosed();
	}
	
	public void cerrar() {
		try {
			if(cliente!=null) {
				cliente.close();
			}
		}catch(IOException io) {}
	}

}
