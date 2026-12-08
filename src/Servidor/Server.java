package Servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;

public class Server {
	
	public static void main(String[] args) {
		
		
		try(ServerSocket server = new ServerSocket(9999)){
			
			ExecutorService pool = Executors.newCachedThreadPool();
			BlockingDeque<Clientes> brisca = new LinkedBlockingDeque<>();
			
			while(true) {
				try {
					Socket cliente = server.accept();
					pool.execute(new AtenderServidor(cliente,brisca));
				}catch(IOException io) {
					io.printStackTrace();
				}
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
