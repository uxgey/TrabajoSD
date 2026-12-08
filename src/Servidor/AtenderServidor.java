package Servidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingDeque;

import MD.OPCIONES;

public class AtenderServidor extends Thread {

	private Socket cliente;
	private ObjectOutputStream out;
	private ObjectInputStream in;
	private BlockingDeque<Clientes> bris;
	
	public AtenderServidor(Socket cliente, BlockingDeque<Clientes> brisca) {
		this.cliente = cliente;
		try {
			out = new ObjectOutputStream(cliente.getOutputStream());
			out.flush();
			in = new ObjectInputStream(cliente.getInputStream());
		}catch(IOException io) {
			io.printStackTrace();
		}
		bris = brisca;
	}
	
	public void run() {
		List<JugadorServidor> jugador = new LinkedList<>();
		try {
			OPCIONES op = (OPCIONES) in.readObject();
			if(op.equals(OPCIONES.BRISCA)) {
				if(bris.isEmpty()) {
					bris.add(new Clientes(cliente,out,in));
					long t = System.currentTimeMillis();
					while(bris.contains(cliente) && System.currentTimeMillis() < 3000);
					
					if(bris.contains(cliente)) {
						bris.remove(cliente);
						jugador.add(new JuegaServ(out,in));
						jugador.add(new BriscaBot());
					}
				}else {
					Clientes s = bris.pollFirst();
					jugador.add(new JuegaServ(s.out(),s.in()));
					jugador.add(new JuegaServ(out,in));
				}
				BRISCA bris = new BRISCA(jugador);
			}
		}catch(IOException io) {
			io.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
}
