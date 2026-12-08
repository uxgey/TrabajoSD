package Servidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Clientes {
	
	private Socket cliente;
	private ObjectInputStream in;
	private ObjectOutputStream out;
	
	public Clientes(Socket c) {
		cliente = c;
		try {
			out = new ObjectOutputStream(cliente.getOutputStream());
			out.flush();
			in = new ObjectInputStream(cliente.getInputStream());
		}catch(IOException io) {
			io.printStackTrace();
		}
	}
	
	public Clientes(Socket s,ObjectOutputStream out, ObjectInputStream in) {
		cliente = s;
		this.out=out;
		this.in=in;
	}
	
	public ObjectInputStream in() {
		return in;
	}
	
	public ObjectOutputStream out() {
		return out;
	}

	public Socket get() {
		return cliente;
	}
}
